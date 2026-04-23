void main() {
    Progression<Integer> intProgression = new Progression<>(1, 1, 5);
    for (var num : intProgression) {
        System.out.println(num + " ");
    }
    Progression<Double> doubleProgression = new Progression<>(1.5, 0.5, 5);
    for (var num : doubleProgression) {
        System.out.println(num + " ");
    }
}