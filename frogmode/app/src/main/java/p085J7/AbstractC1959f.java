package p085J7;

import org.conscrypt.Conscrypt;

/* renamed from: J7.f */
/* loaded from: classes3.dex */
public abstract class AbstractC1959f {
    /* renamed from: a */
    public static boolean m4094a() {
        Conscrypt.Version version = Conscrypt.version();
        if (version.major() != 2) {
            if (version.major() <= 2) {
                return false;
            }
        } else if (version.minor() != 1) {
            if (version.minor() <= 1) {
                return false;
            }
        } else if (version.patch() < 0) {
            return false;
        }
        return true;
    }

    /* renamed from: b */
    public static C1961h m4095b() {
        if (C1961h.f7080d) {
            return new C1961h();
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m4096c() {
        return C1961h.f7080d;
    }
}
