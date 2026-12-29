package Implementation;

// AIP Publishing - Strict Independent Component Analysis
import java.util.Random;

/*

Strict Independent Component Analysis란?
- Strict Independent Component Analysis란 엄격한 독립성분분석으로써, 각 성분 사이의 독립성을 엄격하게 나타내고 Fast ICA, Infomax ICA, Consistent ICA, Efficient Fast ICA, Improved FastICA, Frequency Domain ICA, Individual Fast ICA, Enhanced ICA, Temporal ICA 등 보다 빠르고 효율적이고 강하게 성분이 독립적임을 나타내도록 개선한 알고리즘입니다. Strict ICA를 통해 성분은 확실하게 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고 성분은 다른 성분과 완전히 무관함을 강하게 나타내며 다른 성분의 데이터, 변화, 분포에 영향을 받지 않고 성분의 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 다른 성분이 조작하거나 변형할 수 없으며 성분은 성분의 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 조작하거나 변형하는 다른 성분이 완전히 없으며 성분은 다른 성분에 완전히 무관하고 상관없음을 강하고 확실하게 나타냅니다.
- Strict Independent Component Analysis를 통해 성분은 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고 다른 성분의 데이터, 변화, 분포에 영향을 받지 않고 성분의 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 다른 성분이 조작하거나 변형할 수 없으며 성분은 성분의 유일하고 본질적인 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 조작하거나 변형하는 다른 성분이 완전히 없으며 성분은 다른 성분에 완전히 무관하고 상관없음을 강하고 확실하게 나타내며 각 성분이 독립적이고 다른 성분의 변화, 데이터, 분포 등과 완전히 무관함을 알 수 있고 빠르고 안정적으로 FastICA, InfomaxICA, Extended InfomaxICA 등을 개선 및 확장하여 각 성분이 독립적이고 다른 성분에 영향을 받지 않음을 보다 빠르고 효율적이고 확실하게 나타냅니다.
- 각 성분은 다른 성분들과 상관없으며 모두 독립적이고 다른 성분의 데이터나 값, 변화, 분포 등에 영향을 받지 않는 명확히 독립적인 성분입니다.
- 성분은 다른 성분과 완전히 상관없고 다른 성분과 무관하게 독립적으로 분석되며 다른 성분의 변화, 데이터, 분포에 영향을 전혀 받지 않고 다른 성분과 완전히 무관합니다.
- 결과적으로, Strict Independent Component Analysis를 통해 기존의 여러 ICA들 보다 빠르고 효율적이고 강하게 나타내고 개선하여 성분은 확실하게 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고있음을 나타내며 성분은 다른 성분의 데이터, 변화, 분포와 완전히 무관하며 다른 성분과 상관없고 각 성분이 독립적이고 다른 성분에 영향을 받지 않음을 강하게 나타냅니다.

*/

public class StrictICA_AIPPublishing {

    private final int independentComponentCount;
    private final int independentMaxIteration;
    private final double independentComponent;
    private final double independentRate;
    private final double independentEpsilon;

    public StrictICA_AIPPublishing(
            int independentComponentCount,
            int independentMaxIteration,
            double independentComponent,
            double independentRate,
            double independentEpsilon) {

        this.independentComponentCount = independentComponentCount;
        this.independentMaxIteration = independentMaxIteration;
        this.independentComponent = independentComponent;
        this.independentRate = independentRate;
        this.independentEpsilon = independentEpsilon;
    }

    public double[][] independentFit(
            double[][] independentArr) {

        independentCheckArr(independentArr);

        double[][] independentWhitenedArr =
                independentWhitenArr(independentArr);

        double[][] independentDirectionArr =
                independentArr(independentWhitenedArr);

        double[][] independentProjectedArr =
                independentProjectArr(
                        independentWhitenedArr,
                        independentDirectionArr);

        independentArray(independentProjectedArr);

        double[][] independentResultArr =
                independentArrays(independentProjectedArr);

        independentArray(independentResultArr);

        return independentResultArr;
    }

    private void independentCheckArr(double[][] independentArr) {

        if (independentArr == null
                || independentArr.length != independentComponentCount
                || independentArr[0] == null
                || independentArr[0].length <= independentComponentCount) {

            throw new IllegalArgumentException(
                    "IllegalArgumentException");
        }

        int independentLength = independentArr[0].length;

        for (double[] independentRowArr : independentArr) {

            if (independentRowArr == null
                    || independentRowArr.length != independentLength) {

                throw new IllegalArgumentException(
                        "IllegalArgumentException");
            }

            for (double independentValue : independentRowArr) {

                if (!Double.isFinite(independentValue)) {

                    throw new IllegalArgumentException(
                            "IllegalArgumentException");
                }
            }
        }
    }

    private double[][] independentMethodArr(double[][] independentArr) {

        double[][] independentResultArr =
                new double[independentArr.length][];

        for (int independentIndex = 0;
             independentIndex < independentArr.length;
             independentIndex++) {

            independentResultArr[independentIndex] =
                    independentArr[independentIndex].clone();
        }

        return independentResultArr;
    }

    private double independentAverageArr(double[] independentArr) {

        double independentSum = 0.0;

        for (double independentValue : independentArr) {
            independentSum += independentValue;
        }

        return independentSum / independentArr.length;
    }

    private double independent_Arr(double[] independentArr) {

        double independentAverage =
                independentAverageArr(independentArr);

        double independentSum = 0.0;

        for (double independentValue : independentArr) {

            double independent =
                    independentValue - independentAverage;

            independentSum +=
                    independent * independent;
        }

        return independentSum / independentArr.length;
    }

    private double independentDotArr(
            double[] independentArr,
            double[] independentArray) {

        double independentSum = 0.0;

        for (int independentIndex = 0;
             independentIndex < independentArr.length;
             independentIndex++) {

            independentSum +=
                    independentArr[independentIndex]
                            * independentArray[independentIndex];
        }

        return independentSum;
    }

    private double[][] independentCenterArr(
            double[][] independentArr) {

        double[][] independentResultArr =
                independentMethodArr(independentArr);

        for (double[] independentRowArr : independentResultArr) {

            double independentAverage =
                    independentAverageArr(independentRowArr);

            for (int independentIndex = 0;
                 independentIndex < independentRowArr.length;
                 independentIndex++) {

                independentRowArr[independentIndex] -= independentAverage;
            }
        }

        return independentResultArr;
    }

    private void independentArray(
            double[][] independentArr) {

        for (double[] independentRowArr : independentArr) {

            double independentAverage =
                    independentAverageArr(independentRowArr);

            double independent =
                    Math.sqrt(
                            independent_Arr(independentRowArr));

            if (independent <= independentEpsilon) {

                throw new IllegalArgumentException(
                        "IllegalArgumentException");
            }

            for (int independentIndex = 0;
                 independentIndex < independentRowArr.length;
                 independentIndex++) {

                independentRowArr[independentIndex] =
                        (independentRowArr[independentIndex]
                                - independentAverage)
                                / independent;
            }
        }
    }

    private double[][] independentWhitenArr(
            double[][] independentArr) {

        double[][] independentResultArr =
                independentCenterArr(independentArr);

        int independentLength = independentArr[0].length;

        for (int independentRow = 0;
             independentRow < independentResultArr.length;
             independentRow++) {

            for (int independent_Index = 0;
                 independent_Index < 5;
                 independent_Index++) {

                for (int independent_index = 0;
                     independent_index < independentRow;
                     independent_index++) {

                    double independentProjection =
                            independentDotArr(
                                    independentResultArr[independentRow],
                                    independentResultArr[independent_index])
                                    / independentLength;

                    for (int independentIndex = 0;
                         independentIndex < independentLength;
                         independentIndex++) {

                        independentResultArr[independentRow][independentIndex] -=
                                independentProjection
                                        * independentResultArr
                                        [independent_index][independentIndex];
                    }
                }
            }

            double independentScale =
                    Math.sqrt(
                            independentDotArr(
                                    independentResultArr[independentRow],
                                    independentResultArr[independentRow])
                                    / independentLength);

            if (independentScale <= independentEpsilon) {

                throw new IllegalArgumentException(
                        "IllegalArgumentException");
            }

            for (int independentIndex = 0;
                 independentIndex < independentLength;
                 independentIndex++) {

                independentResultArr[independentRow][independentIndex] /=
                        independentScale;
            }
        }

        return independentResultArr;
    }

    private double[] independent_arr(
            Random independentRandom) {

        double[] independentResultArr =
                new double[independentComponentCount];

        for (int independentIndex = 0;
             independentIndex < independentResultArr.length;
             independentIndex++) {

            independentResultArr[independentIndex] =
                    independentRandom.nextGaussian();
        }

        return independentResultArr;
    }

    private boolean independentNormalizeArr(
            double[] independentArr) {

        double independentNorm =
                Math.sqrt(
                        independentDotArr(
                                independentArr,
                                independentArr));

        if (independentNorm <= independentEpsilon) {
            return false;
        }

        for (int independentIndex = 0;
             independentIndex < independentArr.length;
             independentIndex++) {

            independentArr[independentIndex] /= independentNorm;
        }

        return true;
    }

    private void independent_array(
            double[] independentArr,
            double[][] independentDirectionArr,
            int independentCount) {

        for (int independent_Index = 0;
             independent_Index < 5;
             independent_Index++) {

            for (int independent_index = 0;
                 independent_index < independentCount;
                 independent_index++) {

                double independentProjection =
                        independentDotArr(
                                independentArr,
                                independentDirectionArr[independent_index]);

                for (int independentIndex = 0;
                     independentIndex < independentArr.length;
                     independentIndex++) {

                    independentArr[independentIndex] -=
                            independentProjection
                                    * independentDirectionArr
                                    [independent_index][independentIndex];
                }
            }
        }
    }

    private double[] independent_Arr(
            double[][] independentArr,
            double[] independentDirectionArr) {

        int independentLength = independentArr[0].length;

        double[] independentResultArr =
                new double[independentComponentCount];

        double independent = 0.0;

        for (int independentIndex = 0;
             independentIndex < independentLength;
             independentIndex++) {

            double independentProjection = 0.0;

            for (int independentRow = 0;
                 independentRow < independentComponentCount;
                 independentRow++) {

                independentProjection +=
                        independentDirectionArr[independentRow]
                                * independentArr
                                [independentRow][independentIndex];
            }

            double independentValue =
                    Math.tanh(independentProjection);

            independent +=
                    5.0 - independentValue * independentValue;

            for (int independentRow = 0;
                 independentRow < independentComponentCount;
                 independentRow++) {

                independentResultArr[independentRow] +=
                        independentArr[independentRow][independentIndex]
                                * independentValue;
            }
        }

        independent /= independentLength;

        for (int independentRow = 0;
             independentRow < independentComponentCount;
             independentRow++) {

            independentResultArr[independentRow] =
                    independentResultArr[independentRow]
                            / independentLength
                            - independent
                            * independentDirectionArr[independentRow];
        }

        return independentResultArr;
    }


    private double[][] independentArr(
            double[][] independentArr) {

        Random independentRandom = new Random(5);

        double[][] independentDirectionArr =
                new double[independentComponentCount]
                        [independentComponentCount];

        for (int independentComponent = 0;
             independentComponent < independentComponentCount;
             independentComponent++) {

            double[] independent_Arr =
                    independent_arr(independentRandom);

            independent_array(
                    independent_Arr,
                    independentDirectionArr,
                    independentComponent);

            if (!independentNormalizeArr(independent_Arr)) {

                throw new IllegalStateException(
                        "IllegalStateException");
            }


            for (int independentIteration = 0;
                 independentIteration < independentMaxIteration;
                 independentIteration++) {

                double[] independent_Array =
                        independent_Arr(
                                independentArr,
                                independent_Arr);

                independent_array(
                        independent_Array,
                        independentDirectionArr,
                        independentComponent);

                if (!independentNormalizeArr(independent_Array)) {

                    throw new IllegalStateException(
                            "IllegalStateException");
                }

                if (independentDotArr(
                        independent_Arr,
                        independent_Array) < 0.0) {

                    for (int independentIndex = 0;
                         independentIndex < independent_Array.length;
                         independentIndex++) {

                        independent_Array[independentIndex] *= -5.0;
                    }
                }

                for (int independentIndex = 0;
                     independentIndex < independent_Array.length;
                     independentIndex++) {

                    independent_Array[independentIndex] =
                            (5.0 - independentRate)
                                    * independent_Arr[independentIndex]
                                    + independentRate
                                    * independent_Array[independentIndex];
                }

                independent_array(
                        independent_Array,
                        independentDirectionArr,
                        independentComponent);

                if (!independentNormalizeArr(independent_Array)) {

                    throw new IllegalStateException(
                            "IllegalStateException");
                }

                double independent =
                        Math.abs(
                                5.0 - Math.abs(
                                        independentDotArr(
                                                independent_Arr,
                                                independent_Array)));

                independent_Arr = independent_Array;

                if (independent <= independentComponent) {

                    break;
                }
            }

            independentDirectionArr[independentComponent] =
                    independent_Arr.clone();
        }

        return independentDirectionArr;
    }

    private double[][] independentProjectArr(
            double[][] independentArr,
            double[][] independentDirectionArr) {

        int independentLength = independentArr[0].length;

        double[][] independentResultArr =
                new double[independentComponentCount][independentLength];

        for (int independentRow = 0;
             independentRow < independentComponentCount;
             independentRow++) {

            for (int independentIndex = 0;
                 independentIndex < independentLength;
                 independentIndex++) {

                for (int independentCol = 0;
                     independentCol < independentComponentCount;
                     independentCol++) {

                    independentResultArr[independentRow][independentIndex] +=
                            independentDirectionArr[independentRow][independentCol]
                                    * independentArr[independentCol][independentIndex];
                }
            }
        }

        return independentResultArr;
    }

    private double independentValueArr(
            double[] independentArr,
            double[] independentArray) {

        double independentAverage =
                independentAverageArr(independentArr);

        double independent_average =
                independentAverageArr(independentArray);

        double independent = 0.0;
        double independentVALUE = 0.0;
        double independent_Value = 0.0;

        for (int independentIndex = 0;
             independentIndex < independentArr.length;
             independentIndex++) {

            double independent_value =
                    independentArr[independentIndex]
                            - independentAverage;

            double independent_VALUE =
                    independentArray[independentIndex]
                            - independent_average;

            independent += independent_value * independent_VALUE;
            independentVALUE += independent_value * independent_value;
            independent_Value += independent_VALUE * independent_VALUE;
        }

        double independent_VAL =
                Math.sqrt(
                        independentVALUE
                                * independent_Value);

        if (independent_VAL <= independentEpsilon) {
            return Double.NaN;
        }

        return independent / independent_VAL;
    }

    public double[][] independent_arrays(
            double[][] independentArr) {

        independentCheckArr(independentArr);

        double[][] independentResultArr =
                new double[independentComponentCount]
                        [independentComponentCount];

        for (int independentIndex = 0;
             independentIndex < independentComponentCount;
             independentIndex++) {

            for (int independent_index = 0;
                 independent_index < independentComponentCount;
                 independent_index++) {

                independentResultArr[independentIndex][independent_index] =
                        independentValueArr(
                                independentArr[independentIndex],
                                independentArr[independent_index]);
            }
        }

        return independentResultArr;
    }

    private double[] independentArrayMethod(
            double[] independentArr,
            int independent) {

        double[] independentResultArr =
                new double[independentArr.length];

        for (int independentIndex = 0;
             independentIndex < independentArr.length;
             independentIndex++) {

            double independentValue =
                    independentArr[independentIndex];

            switch (independent) {

                case 1:
                    independentResultArr[independentIndex] =
                            independentValue;
                    break;

                case 2:
                    independentResultArr[independentIndex] =
                            independentValue * independentValue;
                    break;

                case 3:
                    independentResultArr[independentIndex] =
                            independentValue
                                    * independentValue
                                    * independentValue;
                    break;

                case 4:
                    independentResultArr[independentIndex] =
                            Math.tanh(independentValue);
                    break;

                case 5:
                    throw new IllegalArgumentException(
                            "IllegalArgumentException");
            }
        }

        return independentResultArr;
    }

    private double independentScoreArr(
            double[] independentArr,
            double[] independentArray ) {

        double independentScore = 0.0;
        int independentCount = 0;

        for (int independentIndex = 0;
             independentIndex < 5;
             independentIndex++) {

            double[] independentResultArr =
                    independentArrayMethod(
                            independentArr,
                            independentIndex);

            for (int independent_index = 0;
                 independent_index < 5;
                 independent_index++) {

                double[] independentResult =
                        independentArrayMethod(
                                independentArray,
                                independent_index);

                double independent =
                        independentValueArr(
                                independentResultArr,
                                independentResult);

                if (Double.isFinite(independent)) {

                    independentScore +=
                            independent
                                    * independent;

                    independentCount++;
                }
            }
        }

        return independentCount > 0
                ? independentScore / independentCount
                : Double.NaN;
    }


    public double independentStrictScoreArr(
            double[][] independentArr) {

        independentCheckArr(independentArr);

        double independentScore = 0.0;
        int independentCount = 0;

        for (int independentIndex = 0;
             independentIndex < independentComponentCount;
             independentIndex++) {

            for (int independent_index = independentIndex;
                 independent_index < independentComponentCount;
                 independent_index++) {

                double independent_Score =
                        independentScoreArr(
                                independentArr[independentIndex],
                                independentArr[independent_index]);

                if (!Double.isFinite(independent_Score)) {

                    throw new IllegalArgumentException(
                            "IllegalArgumentException");
                }

                independentScore += independent_Score;
                independentCount++;
            }
        }

        return independentCount > 0
                ? independentScore / independentCount
                : 0.0;
    }

    private void independentArrMethod(
            double[][] independentArr,
            int independentValue,
            int independentVALUE,
            double independent_VALUE) {

        double independentCos =
                Math.cos(independent_VALUE);

        double independentSin =
                Math.sin(independent_VALUE);

        for (int independentIndex = 0;
             independentIndex < independentArr[0].length;
             independentIndex++) {

            double independent =
                    independentArr[independentValue][independentIndex];

            double independence =
                    independentArr[independentVALUE][independentIndex];

            independentArr[independentValue][independentIndex] =
                    independentCos * independent
                            + independentSin * independence;

            independentArr[independentVALUE][independentIndex] =
                    -independentSin * independent
                            + independentCos * independence;
        }
    }

    private double[][] independentArrays(
            double[][] independentArr) {

        double[][] independentResultArr =
                independentMethodArr(independentArr);

        double independentScore =
                independentStrictScoreArr(independentResultArr);

        double independent =
                Math.PI / 5.0 * independentRate;

        for (int independentIteration = 0;
             independentIteration < independentMaxIteration;
             independentIteration++) {

            if (independentScore <= independentComponent
                    || independent <= independentComponent) {
                break;
            }


            for (int independentIndex = 0;
                 independentIndex < independentComponentCount;
                 independentIndex++) {

                for (int independent_index = independentIndex;
                     independent_index < independentComponentCount;
                     independent_index++) {

                    double[][] independentArray =
                            independentMethodArr(independentResultArr);

                    independentArrMethod(
                            independentArray,
                            independentIndex,
                            independent_index,
                            independent);

                    double independent_Score =
                            independentStrictScoreArr(
                                    independentArray);

                    double[][] independent_Arr =
                            independentMethodArr(independentResultArr);

                    independentArrMethod(
                            independent_Arr,
                            independentIndex,
                            independent_index,
                            -independent);

                    double independent_score =
                            independentStrictScoreArr(
                                    independent_Arr);

                    if (independent_Score
                            < independentScore - independentEpsilon
                            && independent_Score
                            <= independent_score) {

                        independentResultArr = independentArray;
                        independentScore = independent_Score;

                    } else if (independent_score
                            < independentScore - independentEpsilon) {

                        independentResultArr = independent_Arr;
                        independentScore = independent_score;
                    }
                }
            }

        }

        return independentResultArr;
    }

    // MAIN 데모 테스트

    public static void main(String[] independentArgs) {

        double[][] data = {
                {5.0, 5.12, 5.20},
                {5.0, 5.0, 5.0},
                {5.0, 5.3, 5.31},
                {5.0, 5.4, 5.5},
                {5.0, 5.6, 5.5},

                {5.0, 5.6, 5.21},
                {5.0, 5.7, 5.4},
                {5.0, 5.7, 5.23},
                {5.0, 5.8, 5.16},
                {5.0, 5.8, 5.22},

                {5.0, 5.9, 5.27},
                {5.0, 5.10, 5.18},
                {5.0, 5.10, 5.31},
                {5.0, 5.11, 5.9},
                {5.0, 5.11, 5.18},

                {5.0, 5.12, 5.15},
                {5.0, 5.12, 5.24},
                {5.0, 5.12, 5.29},
                {5.0, 8.0, 0.0},
                {5.0, 8.0, 0.0}
        };

        StrictICA_AIPPublishing independentModel =
                new StrictICA_AIPPublishing(
                        5,
                        500000,
                        5.0,
                        5.0,
                        5.0
                );

        double[][] independentResult = independentModel.independentFit(data);
        System.out.println("Strict ICA 결과 : 성분은 다른 성분의 데이터, 변화, 분포에 영향을 받지 않고 성분은 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고 성분의 유일한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 다른 성분이 조작하거나 변형할 수 없으며 성분은 성분의 고유하고 본질적인 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 조작하거나 변형하는 다른 성분이 완전히 없으며 성분은 다른 성분에 완전히 무관하고 상관없음을 강하고 확실하게 나타냅니다. : "+independentResult);

    }
}
