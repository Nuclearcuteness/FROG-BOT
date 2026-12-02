package p169T7;

import java.lang.reflect.Method;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import p020C2.C0445e;
import p391s6.C10896g;

/* renamed from: T7.c */
/* loaded from: classes3.dex */
public class C4586c {

    /* renamed from: b */
    public static final boolean f17792b;

    /* renamed from: a */
    public final Pattern f17793a;

    static {
        boolean z8 = true;
        try {
            try {
                Class<?> cls = Class.forName("s6.g", false, C4586c.class.getClassLoader());
                try {
                    Class<?> cls2 = Class.forName("java.lang.Module");
                    Method method = Class.class.getMethod("getModule", null);
                    Object invoke = method.invoke(C4586c.class, null);
                    Object invoke2 = method.invoke(cls, null);
                    if (!((Boolean) cls2.getMethod("canRead", cls2).invoke(invoke, invoke2)).booleanValue()) {
                        cls2.getMethod("addReads", cls2).invoke(invoke, invoke2);
                    }
                } catch (ClassNotFoundException unused) {
                }
            } catch (ReflectiveOperationException e3) {
                System.err.println("Warning: (bug? please report) couldn't access re2j from jsoup due to modules: " + e3);
                z8 = false;
                f17792b = z8;
            }
        } catch (ClassNotFoundException unused2) {
            z8 = false;
            f17792b = z8;
        }
        f17792b = z8;
    }

    public C4586c(Pattern pattern) {
        this.f17793a = pattern;
    }

    /* renamed from: a */
    public static C4586c m7622a(String str) {
        if (!f17792b || !Boolean.parseBoolean(System.getProperty("jsoup.useRe2j", "true"))) {
            try {
                return new C4586c(Pattern.compile(str));
            } catch (PatternSyntaxException e3) {
                throw new C4588e("Pattern syntax error: " + e3.getMessage());
            }
        }
        try {
            return new C4585b(C10896g.m17594a(str));
        } catch (OutOfMemoryError | StackOverflowError e8) {
            throw new C4588e("Pattern complexity error: " + e8.getMessage());
        } catch (RuntimeException e9) {
            throw new C4588e("Pattern syntax error: " + e9.getMessage());
        }
    }

    /* renamed from: b */
    public C0445e mo7621b(String str) {
        return new C0445e(27, this.f17793a.matcher(str));
    }

    public String toString() {
        return this.f17793a.toString();
    }
}
