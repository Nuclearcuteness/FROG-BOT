package p208Y1;

/* renamed from: Y1.e */
/* loaded from: classes3.dex */
public abstract class AbstractC5724e {

    /* renamed from: m */
    public final /* synthetic */ int f22681m = 1;

    /* renamed from: n */
    public int f22682n;

    public /* synthetic */ AbstractC5724e() {
    }

    /* renamed from: c */
    public static String m9530c(int i8) {
        return "" + ((char) ((i8 >> 24) & 255)) + ((char) ((i8 >> 16) & 255)) + ((char) ((i8 >> 8) & 255)) + ((char) (i8 & 255));
    }

    /* renamed from: b */
    public void m9531b(int i8) {
        this.f22682n = i8 | this.f22682n;
    }

    /* renamed from: d */
    public boolean m9532d(int i8) {
        return (this.f22682n & i8) == i8;
    }

    public String toString() {
        switch (this.f22681m) {
            case 0:
                return m9530c(this.f22682n);
            default:
                return super.toString();
        }
    }

    public AbstractC5724e(int i8) {
        this.f22682n = i8;
    }
}
