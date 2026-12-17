package fr.rolfie;

import java.math.BigInteger;
import java.util.*;
import java.util.stream.Collectors;

public class DayFive {
    static String input = "[9] [*9] [/2] [1->9] [oct] [bksp]";


    static String zeroDisplay = "0";

    interface Operation {
        String computeDisplay(String display);

        boolean canBeApplyToZero();
    }

    static Operation fromString(String input) {
        if (input.contains("oct")) {
            return new Octal();
        } else if (input.contains("bksp")) {
            return new Bksp();
        } else if (input.contains("*")) {
            return new Multiply(Character.getNumericValue(input.charAt(2)));
        } else if (input.contains("/")) {
            return new Divide(Character.getNumericValue(input.charAt(2)));
        } else if (input.contains("->")) {
            return new Replace(Character.getNumericValue(input.charAt(1)), Character.getNumericValue(input.charAt(4)));
        } else {
            return new Append(Character.getNumericValue(input.charAt(1)));
        }
    }

    record Append(int value) implements Operation {
        @Override
        public String computeDisplay(String display) {
            if (0 == value) {
                return DayFive.zeroDisplay;
            }
            if (DayFive.zeroDisplay.equals(display)) {
                return String.valueOf(value);
            }
            return display + value;
        }

        @Override
        public String toString() {
            return "[" + value + "]";
        }

        @Override
        public boolean canBeApplyToZero() {
            return true;
        }
    }

    record Multiply(int value) implements Operation {
        @Override
        public String computeDisplay(String display) {
            return String.valueOf(Integer.parseInt(display) * value);
        }

        @Override
        public String toString() {
            return "[*" + value + "]";
        }

        @Override
        public boolean canBeApplyToZero() {
            return false;
        }
    }

    record Divide(int value) implements Operation {
        @Override
        public String computeDisplay(String display) {
            return String.valueOf(Math.floorDiv(Integer.parseInt(display), value));
        }

        @Override
        public String toString() {
            return "[/" + value + "]";
        }

        @Override
        public boolean canBeApplyToZero() {
            return false;
        }
    }

    record Replace(int from, int to) implements Operation {
        @Override
        public String computeDisplay(String display) {
            return display.replaceAll(from + "", to + "");
        }

        @Override
        public String toString() {
            return "[" + from + "->" + to + "]";
        }

        @Override
        public boolean canBeApplyToZero() {
            return from == 0;
        }
    }

    static class Octal implements Operation {
        @Override
        public String computeDisplay(String display) {
            return Integer.toOctalString(Integer.parseInt(display));
        }

        @Override
        public boolean canBeApplyToZero() {
            return false;
        }

        @Override
        public String toString() {
            return "[oct]";
        }
    }

    static class Bksp implements Operation {
        @Override
        public String computeDisplay(String display) {
            return display.substring(0, display.length() - 1);
        }

        @Override
        public boolean canBeApplyToZero() {
            return false;
        }

        @Override
        public String toString() {
            return "[bksp]";
        }
    }


    static List<Operation> parseInput(String[] raw) {
        return Arrays.stream(raw)
                .map(DayFive::fromString)
                .toList();
    }

    record Node(String display, Operation operation, List<Node> children, int depth) {

        Node(String display, Operation operation, int depth) {
            this(display, operation, new ArrayList<>(), depth);
        }

        void addChild(Node child) {
            children.add(child);
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            append(sb, "", "");
            return sb.toString();
        }

        private void append(StringBuilder sb, String prefix, String childPrefix) {
            sb.append(prefix).append(display).append('\n');
            for (int i = 0; i < children.size(); i++) {
                boolean last = i == children.size() - 1;
                children.get(i).append(
                        sb,
                        childPrefix + (last ? "└── " : "├── "),
                        childPrefix + (last ? "    " : "│   "));
            }
        }

    }

    static class Bfs {


        private final int maxDepth;
        private final Queue<Node> queue = new LinkedList<>();

        Bfs(int maxDepth) {
            this.maxDepth = maxDepth;
        }

        int run1(List<Operation> operations) {
            final var zeroOperations = operations.stream()
                    .filter(Operation::canBeApplyToZero)
                    .toList();

            final Set<Integer> found = new HashSet<>();
            int depth = 0;

            var first = new Node(zeroDisplay, null, depth);
            queue.add(first);

            while (!queue.isEmpty()) {
                var current = queue.poll();

                var toRun = ("0".equals(current.display) || "".equals(current.display)) ? zeroOperations : operations;

                for (var operation : toRun) {
                    final var newDisplay = operation.computeDisplay(current.display);

                    final int childDepth = current.depth() + 1;
                    final var child = new Node(newDisplay, operation, childDepth);

                    found.add(Integer.parseInt(newDisplay.isEmpty() ? zeroDisplay : newDisplay));
//                    current.addChild(child);
                    if (child.depth < maxDepth) {
                        queue.add(child);
                    }
                }
            }

            IO.println(Display.render(first));
            return found.stream().mapToInt(Integer::intValue).sum();
        }

        int run2(List<Operation> operations) {
            final var zeroOperations = operations.stream()
                    .filter(Operation::canBeApplyToZero)
                    .toList();

            final Set<Integer> found = new HashSet<>();
            int depth = 0;

            var first = new Node(zeroDisplay, null, depth);
            queue.add(first);

            while (!queue.isEmpty()) {
                var current = queue.poll();

                var toRun = ("0".equals(current.display) || "".equals(current.display)) ? zeroOperations : operations;

                for (var operation : toRun) {
                    final var newDisplay = operation.computeDisplay(current.display);
                    if (newDisplay.length() > maxDepth) {
                        continue;
                    }

                    final int newDisplayAsInt = Integer.parseInt(newDisplay.isEmpty() ? zeroDisplay : newDisplay);
                    if (found.contains(newDisplayAsInt)) {
                        continue;
                    }

                    final int childDepth = current.depth() + 1;
                    final var child = new Node(newDisplay, operation, childDepth);

                    found.add(newDisplayAsInt);

//                    current.addChild(child);

                    queue.add(child);
                }

            }

            IO.println(Display.render(first));
            return found.stream().mapToInt(Integer::intValue).sum();
        }

    }

    static class Display {

        static String render(Node root) {
            List<Node> nodes = new ArrayList<>();
            Map<Node, String> paths = new IdentityHashMap<>();
            collect(root, "", nodes, paths);
            nodes.sort(Comparator.comparing(Display::numericValue));
            return nodes.stream()
                    .map(n -> numericValue(n) + ": " + paths.get(n))
                    .collect(Collectors.joining("\n"));
        }

        private static void collect(Node node, String parentPath, List<Node> nodes, Map<Node, String> paths) {
            var path = node.operation() == null ? parentPath : parentPath + node.operation();
            nodes.add(node);
            paths.put(node, path.isEmpty() ? "(no buttons pushed)" : path);
            for (var child : node.children()) {
                collect(child, path, nodes, paths);
            }
        }

        private static BigInteger numericValue(Node node) {
            return node.display().isEmpty() ? BigInteger.ZERO : new BigInteger(node.display());
        }
    }

    static void main() {
        final var operations = parseInput(input.split(" "));
        IO.println(operations);

        int total1 = new Bfs(3).run1(operations);
        IO.println(total1);

        int total2 = new Bfs(4).run2(operations);
        IO.println(total2);

    }
}
