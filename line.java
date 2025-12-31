import java.util.Scanner;
import java.util.function.Function;

public class TangentLineCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // ۱. تعریف تابع (در اینجا به عنوان مثال x^2 را در نظر می‌گیریم)
        // در جاوا برای توابع پیچیده باید از کتابخانه‌هایی مثل exp4j استفاده کرد
        // یا به صورت دستی در متد f تعریف کرد.
        System.out.println("این برنامه خط مماس بر تابع f(x) = x^2 + 3x را محاسبه می‌کند.");

        // ۲. دریافت نقطه x0 از کاربر
        System.out.print("نقطه x0 را وارد کنید: ");
        double x0 = scanner.nextDouble();

        // ۳. محاسبه مقدار تابع در x0
        double y0 = f(x0);

        // ۴. محاسبه شیب (مشتق) در نقطه x0 به روش عددی
        double slope = derive(TangentLineCalculator::f, x0);

        // ۵. تشکیل معادله: y = m(x - x0) + y0  =>  y = mx - m*x0 + y0
        double constantTerm = (-slope * x0) + y0;

        System.out.println("--------------------------------");
        System.out.println("نقطه برخورد: (" + x0 + ", " + y0 + ")");
        System.out.println("شیب خط مماس (m): " + slope);
        System.out.printf("معادله خط مماس: y = %.2fx + (%.2f)\n", slope, constantTerm);
        System.out.println("--------------------------------");

        scanner.close();
    }

    // تعریف تابع مورد نظر
    public static double f(double x) {
        return Math.pow(x, 2) + (3 * x); // مثال: f(x) = x^2 + 3x
    }

    // متد محاسبه مشتق در یک نقطه (تعریف ریاضی حد)
    public static double derive(Function<Double, Double> function, double x) {
        double h = 1e-9; // یک عدد بسیار کوچک برای تقریب مشتق
        return (function.apply(x + h) - function.apply(x)) / h;
    }
}
