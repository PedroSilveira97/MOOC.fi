import java.util.Arrays;

public class MainProgram {

	public static int smallest(int[] array) {
		int index = 0;
		int smallestValue = array[0];
		while (index < array.length) {
			if (array[index] < smallestValue)
				smallestValue = array[index];
			index++;
		}
		return smallestValue;
	}

	public static int indexOfSmallest(int[] array) {
		int index = 0;
		while (index < array.length) {
			if (array[index] == smallest(array))
				break;
			index++;
		}
		return index;
	}

	public static int indexOfSmallestFrom(int[] array, int startIndex) {
		int[] newArray = Arrays.copyOfRange(array, startIndex, array.length);
		return indexOfSmallest(newArray) + startIndex;
	}

	public static void swap(int[] array, int index1, int index2) {
		int aux = array[index1];
		array[index1] = array[index2];
		array[index2] = aux;
	}

	public static void sort(int[] array) {
		int index = 0;
		swap(array, indexOfSmallest(array), index);
		index++;
		while (index < array.length) {
			if (array[indexOfSmallestFrom(array, index)] < array[index])
				swap(array, index, indexOfSmallestFrom(array, index));
			index++;
		}
	}

    public static void main(String[] args) {
        // write your test code here
        int[] array = {3, 1, 5, 99, 3, 12};

    }

}
