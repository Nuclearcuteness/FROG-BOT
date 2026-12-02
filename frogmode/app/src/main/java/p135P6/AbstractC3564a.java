package p135P6;

/* renamed from: P6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3564a {

    /* renamed from: a */
    public static final Integer f12928a;

    static {
        Integer num;
        Object obj;
        Integer num2 = null;
        try {
            obj = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Throwable unused) {
        }
        if (obj instanceof Integer) {
            num = (Integer) obj;
            if (num != null && num.intValue() > 0) {
                num2 = num;
            }
            f12928a = num2;
        }
        num = null;
        if (num != null) {
            num2 = num;
        }
        f12928a = num2;
    }
}
