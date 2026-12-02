package p146R0;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* renamed from: R0.B */
/* loaded from: classes.dex */
public abstract class AbstractC3722B {

    /* renamed from: a */
    public static final C3748z f13518a = new C3748z();

    /* renamed from: b */
    public static final long f13519b;

    static {
        long j8 = 0;
        f13519b = (j8 & 4294967295L) | (j8 << 32);
    }

    /* renamed from: a */
    public static final TextDirectionHeuristic m6891a(int i8) {
        return i8 != 0 ? i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? i8 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }
}
