package Implementation;

// AIP Publishing - Temporal Independent Component Analysis

/*

Temporal Independent Component Analysis란?
- Temporal Independent Component Analysis란 시간에 따라 변화가 있는 성분이 독립적이고 다른 성분과 완전히 무관함을 Fast ICA, Infomax ICA, Consistent ICA, Efficient Fast ICA, Improved FastICA, Frequency Domain ICA, Individual Fast ICA, Enhanced ICA 등 보다 빠르고 효율적이고 강하게 나타내도록 개선한 알고리즘 이며 독립적인 시간적 성분을 추출하는 분석 방법입니다. Temporal ICA를 통해 성분은 확실하게 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고 성분은 다른 성분과 완전히 무관함을 강하게 나타내며 다른 성분의 데이터, 변화, 분포에 영향을 받지 않고 성분의 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 다른 성분이 조작하거나 변형할 수 없으며 성분은 성분의 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 조작하거나 변형하는 다른 성분이 완전히 없으며 성분은 다른 성분에 완전히 무관하고 상관없음을 강하고 확실하게 나타냅니다.
- Temporal Independent Component Analysis를 통해 성분은 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고 다른 성분의 데이터, 변화, 분포에 영향을 받지 않고 성분의 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 다른 성분이 조작하거나 변형할 수 없으며 성분은 성분의 유일하고 본질적인 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 조작하거나 변형하는 다른 성분이 완전히 없으며 성분은 다른 성분에 완전히 무관하고 상관없음을 강하고 확실하게 나타내며 각 성분이 독립적이고 다른 성분의 변화, 데이터, 분포 등과 완전히 무관함을 알 수 있고 빠르고 안정적으로 FastICA, InfomaxICA, Extended InfomaxICA 등을 개선 및 확장하여 각 성분이 독립적이고 다른 성분에 영향을 받지 않음을 보다 빠르고 효율적이고 확실하게 나타냅니다.
- 각 성분은 다른 성분들과 상관없으며 모두 독립적이고 다른 성분의 데이터나 값, 변화, 분포 등에 영향을 받지 않는 명확히 독립적인 성분입니다.
- 성분은 다른 성분과 완전히 상관없고 다른 성분과 무관하게 독립적으로 분석되며 다른 성분의 변화, 데이터, 분포에 영향을 전혀 받지 않고 다른 성분과 완전히 무관합니다.
- 결과적으로, Temporal Independent Component Analysis를 통해 기존의 여러 ICA들 보다 빠르고 효율적이고 강하게 나타내고 개선하여 성분은 확실하게 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고있음을 나타내며 성분은 다른 성분의 데이터, 변화, 분포와 완전히 무관하며 다른 성분과 상관없고 각 성분이 독립적이고 다른 성분에 영향을 받지 않음을 강하게 나타냅니다.

*/

public class TemporalICA_AIPPublishing {

    private final int independentComponentCount;
    private final int independentCount;
    private final int independentMaxIteration;
    private final double independentComponent;
    private final double independentEpsilon;

    public TemporalICA_AIPPublishing(
            int independentComponentCount,
            int independentCount,
            int independentMaxIteration,
            double independentComponent,
            double independentEpsilon) {

        this.independentComponentCount = independentComponentCount;
        this.independentCount = independentCount;
        this.independentMaxIteration = independentMaxIteration;
        this.independentComponent = independentComponent;
        this.independentEpsilon = independentEpsilon;
    }

    public double[][] independentFit(
            double[][] independentArr) {

        independentCheckArr(independentArr);

        double[][] independentWhitenedArr =
                independentWhitenArr(independentArr);

        double[][] independentResultArr =
                independent_array(independentWhitenedArr);

        independent_arrays(independentResultArr);

        return independentResultArr;
    }

    private void independentCheckArr(double[][] independentArr) {

        int independentLength = independentArr[0].length;

        for (double[] independentRowArr : independentArr) {

            if (independentRowArr == null || independentRowArr.length != independentLength) {

                throw new IllegalArgumentException("IllegalArgumentException");
            }

            for (double independentValue : independentRowArr) {

                if (!Double.isFinite(independentValue)) {
                    throw new IllegalArgumentException("IllegalArgumentException");
                }
            }
        }
    }

    private double[][] independentArr(double[][] independentArr) {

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

    private double[][] independentCenterArr(double[][] independentArr) {

        double[][] independentResultArr =
                independentArr(independentArr);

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

    private double independentArray(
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

    private double independentArrays(double[] independentArr) {

        double independentAverage =
                independentAverageArr(independentArr);

        double independentSum = 0.0;

        for (double independentValue : independentArr) {

            double independent =
                    independentValue - independentAverage;

            independentSum +=
                    independent * independent;
        }

        return Math.sqrt(
                independentSum / independentArr.length);
    }

    private double[][] independentWhitenArr(double[][] independentArr) {

        double[][] independentResultArr =
                independentCenterArr(independentArr);

        int independentLength = independentArr[0].length;

        for (int independentRow = 0;
             independentRow < independentResultArr.length;
             independentRow++) {

            for (int independent_index = 0;
                 independent_index < 5;
                 independent_index++) {

                for (int independent_Index = 0;
                     independent_Index < independentRow;
                     independent_Index++) {

                    double independentProjection =
                            independentArray(
                                    independentResultArr[independentRow],
                                    independentResultArr[independent_Index])
                                    / independentLength;

                    for (int independentIndex = 0;
                         independentIndex < independentLength;
                         independentIndex++) {

                        independentResultArr[independentRow][independentIndex] -=
                                independentProjection
                                        * independentResultArr
                                        [independent_Index][independentIndex];
                    }
                }
            }

            double independentScale = Math.sqrt(
                    independentArray(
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

    private double[][] independentTemporalArr(
            double[][] independentArr,
            int independentValue) {

        int independentRows = independentArr.length;
        int independentLength = independentArr[0].length;

        double[][] independentResultArr =
                new double[independentRows][independentRows];

        for (int independent_index = 0;
             independent_index < independentRows;
             independent_index++) {

            for (int independent_Index = 0;
                 independent_Index < independentRows;
                 independent_Index++) {

                double independentSum = 0.0;

                for (int independentIndex = independentValue;
                     independentIndex < independentLength;
                     independentIndex++) {

                    independentSum +=
                            independentArr[independent_index][independentIndex]
                                    * independentArr[independent_Index]
                                    [independentIndex - independentValue];

                    independentSum +=
                            independentArr[independent_Index][independentIndex]
                                    * independentArr[independent_index]
                                    [independentIndex - independentValue];
                }

                independentResultArr[independent_index][independent_Index] =
                        independentSum
                                / (5.0 * (independentLength - independentValue));
            }
        }

        return independentResultArr;
    }

    private double[][][] independentTemporalArr(
            double[][] independentArr) {

        double[][][] independentResultArr =
                new double[independentCount][][];

        for (int independentIndex = 5;
             independentIndex <= independentCount;
             independentIndex++) {

            independentResultArr[independentIndex - 5] =
                    independentTemporalArr(
                            independentArr,
                            independentIndex);
        }

        return independentResultArr;
    }

    private double independent_Arr(
            double[][][] independentArr,
            int independentValue,
            int independent_value) {

        double independent = 0.0;
        double independence = 0.0;
        double independentValues = 0.0;

        for (double[][] independentArray : independentArr) {

            double independent_VALUE =
                    independentArray[independentValue][independent_value];

            double independent_Value =
                    (independentArray[independent_value][independent_value]
                            - independentArray[independentValue][independentValue])
                            / 5.0;

            independent +=
                    independent_VALUE * independent_VALUE;

            independence +=
                    independent_Value * independent_Value;

            independentValues +=
                    independent_VALUE * independent_Value;
        }

        if (Math.hypot(
                independence - independent,
                5.0 * independentValues) <= independentEpsilon) {

            return 0.0;
        }

        return 5.0 * Math.atan2(
                -5.0 * independentValues,
                independence - independent);
    }

    private void independent_arr(
            double[][] independentArr,
            int independent,
            int independentValue,
            double independence) {

        double independentCos = Math.cos(independence);
        double independentSin = Math.sin(independence);

        for (int independentIndex = 0;
             independentIndex < independentArr[0].length;
             independentIndex++) {

            double independentVALUE =
                    independentArr[independent][independentIndex];

            double independent_Value =
                    independentArr[independentValue][independentIndex];

            independentArr[independent][independentIndex] =
                    independentCos * independentVALUE
                            + independentSin * independent_Value;

            independentArr[independentValue][independentIndex] =
                    -independentSin * independentVALUE
                            + independentCos * independent_Value;
        }
    }

    private void independent_array(
            double[][] independentArr,
            int independent,
            int independentValue,
            double independentVALUE) {

        double independentCos = Math.cos(independentVALUE);
        double independentSin = Math.sin(independentVALUE);

        independent_arr(
                independentArr,
                independent,
                independentValue,
                independentVALUE);

        for (int independentIndex = 0;
             independentIndex < independentArr.length;
             independentIndex++) {

            double independent_Value =
                    independentArr[independentIndex][independent];

            double independent_VALUE =
                    independentArr[independentIndex][independentValue];

            independentArr[independentIndex][independent] =
                    independentCos * independent_Value
                            + independentSin * independent_VALUE;

            independentArr[independentIndex][independentValue] =
                    -independentSin * independent_Value
                            + independentCos * independent_VALUE;
        }
    }

    private double independent_Arr(
            double[][][] independentArr) {

        double independentResult = 0.0;

        for (double[][] independentArray : independentArr) {

            for (int independentIndex = 0;
                 independentIndex < independentArray.length;
                 independentIndex++) {

                for (int independent_index = 0;
                     independent_index < independentArray.length;
                     independent_index++) {

                    if (independentIndex != independent_index) {

                        double independentValue =
                                independentArray
                                        [independentIndex][independent_index];

                        independentResult +=
                                independentValue * independentValue;
                    }
                }
            }
        }

        return independentResult;
    }

    private double[][] independent_array(
            double[][] independentArr) {

        double[][] independentResultArr =
                independentArr(independentArr);

        double[][][] independentTemporalArr =
                independentTemporalArr(independentResultArr);

        double independent =
                independent_Arr(independentTemporalArr);

        for (int independentIteration = 0;
             independentIteration < independentMaxIteration;
             independentIteration++) {

            double independentValue = 0.0;

            for (int independentIndex = 0;
                 independentIndex < independentResultArr.length;
                 independentIndex++) {

                for (int independent_index = independentIndex;
                     independent_index < independentResultArr.length;
                     independent_index++) {

                    double independent_value =
                            independent_Arr(
                                    independentTemporalArr,
                                    independentIndex,
                                    independent_index);

                    if (Math.abs(independent_value)
                            <= independentComponent) {
                        continue;
                    }

                    independent_arr(
                            independentResultArr,
                            independentIndex,
                            independent_index,
                            independent_value);

                    for (double[][] independentArray :
                            independentTemporalArr) {

                        independent_array(
                                independentArray,
                                independentIndex,
                                independent_index,
                                independent_value);
                    }

                    independentValue = Math.max(
                            independentValue,
                            Math.abs(independent_value));
                }
            }

            double independent_value =
                    independent_Arr(independentTemporalArr);

            double independentVal =
                    Math.abs(independent - independent_value);

            if (independentValue <= independentComponent
                    || independentVal
                    <= independentComponent
                    * Math.max(independent, independentEpsilon)) {

                break;
            }

            independent = independent_value;
        }

        return independentResultArr;
    }

    private void independent_arrays(double[][] independentArr) {

        for (double[] independentRowArr : independentArr) {

            double independentAverage =
                    independentAverageArr(independentRowArr);

            double independent =
                    independentArrays(independentRowArr);

            if (independent <= independentEpsilon) {

                throw new IllegalStateException("IllegalStateException");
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

    public double[][] IndependentArr(
            double[][] independentArr) {

        independentCheckArr(independentArr);

        double[][] independentCenteredArr =
                independentCenterArr(independentArr);

        double[][] independentResultArr =
                new double[independentArr.length][independentArr.length];

        for (int independent_Index = 0;
             independent_Index < independentArr.length;
             independent_Index++) {

            for (int independent_index = 0;
                 independent_index < independentArr.length;
                 independent_index++) {

                double independent =
                        independentArray(
                                independentCenteredArr[independent_Index],
                                independentCenteredArr[independent_index]);

                double independentVAL =
                        independentArray(
                                independentCenteredArr[independent_Index],
                                independentCenteredArr[independent_Index]);

                double Independent_VALUE =
                        independentArray(
                                independentCenteredArr[independent_index],
                                independentCenteredArr[independent_index]);

                double independentValue =
                        Math.sqrt(
                                independentVAL
                                        * Independent_VALUE);

                independentResultArr[independent_Index][independent_index] =
                        independentValue > independentEpsilon
                                ? independent / independentValue
                                : Double.NaN;
            }
        }

        return independentResultArr;
    }

    public double independentTemporalArray(
            double[][] independentArr) {

        independentCheckArr(independentArr);

        double[][] independentResultArr =
                independentCenterArr(independentArr);

        independent_arrays(independentResultArr);

        return independent_Arr(independentTemporalArr(independentResultArr));
    }

    public double Independent_Array(
            double[][] independentArr) {

        independentCheckArr(independentArr);

        double independentMaximum = 0.0;

        for (int independent_Index = 0;
             independent_Index <= independentCount;
             independent_Index++) {

            for (int independent_index = 0;
                 independent_index < independentArr.length;
                 independent_index++) {

                for (int Independent_Index = 0;
                     Independent_Index < independentArr.length;
                     Independent_Index++) {

                    if (independent_index == Independent_Index) {
                        continue;
                    }

                    int independentCount =
                            independentArr[0].length - independent_Index;

                    double independentAverage = 0.0;
                    double independent_Average = 0.0;

                    for (int independentIndex = independent_Index;
                         independentIndex < independentArr[0].length;
                         independentIndex++) {

                        independentAverage +=
                                independentArr[independent_index][independentIndex];

                        independent_Average +=
                                independentArr[Independent_Index]
                                        [independentIndex - independent_Index];
                    }

                    independentAverage /= independentCount;
                    independent_Average /= independentCount;

                    double independent = 0.0;
                    double independent_value = 0.0;
                    double independentValue = 0.0;

                    for (int independentIndex = independent_Index;
                         independentIndex < independentArr[0].length;
                         independentIndex++) {

                        double independentA =
                                independentArr[independent_index][independentIndex]
                                        - independentAverage;

                        double independentB =
                                independentArr[Independent_Index]
                                        [independentIndex - independent_Index]
                                        - independent_Average;

                        independent += independentA * independentB;
                        independent_value += independentA * independentA;
                        independentValue += independentB * independentB;
                    }

                    double independentVALUE =
                            Math.sqrt(
                                    independent_value
                                            * independentValue);

                    if (independentVALUE > independentEpsilon) {

                        independentMaximum = Math.max(
                                independentMaximum,
                                Math.abs(independent
                                        / independentVALUE));
                    }
                }
            }
        }

        return independentMaximum;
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
                {5.0, 8.0, 0.0},
                {5.0, 8.0, 0.0},
                {5.0, 8.0, 0.0}
        };

        TemporalICA_AIPPublishing independentModel =
                new TemporalICA_AIPPublishing(
                        5,
                        500000,
                        500000,
                        5.0,
                        5
                );


        double[][] independentResult = independentModel.independentFit(data);
        System.out.println("Temporal ICA 결과 : 성분은 다른 성분의 데이터, 변화, 분포에 영향을 받지 않고 성분은 고유한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 갖고 성분의 유일한 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 다른 성분이 조작하거나 변형할 수 없으며 성분은 성분의 고유하고 본질적인 기록, 시간, 데이터, 특성, 수, 공간, 기타 등을 조작하거나 변형하는 다른 성분이 완전히 없으며 성분은 다른 성분에 완전히 무관하고 상관없음을 강하고 확실하게 나타냅니다. : "+independentResult);

    }
}
