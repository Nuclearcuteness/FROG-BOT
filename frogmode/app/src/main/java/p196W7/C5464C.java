package p196W7;

/* renamed from: W7.C */
/* loaded from: classes3.dex */
public final class C5464C {

    /* renamed from: a */
    public final /* synthetic */ int f22178a = 0;

    /* renamed from: b */
    public final String f22179b;

    /* renamed from: c */
    public final String f22180c;

    public C5464C(C5511a c5511a, String str) {
        c5511a.getClass();
        this.f22179b = c5511a.m9128T();
        this.f22180c = str;
    }

    public String toString() {
        switch (this.f22178a) {
            case 0:
                return "<" + this.f22179b + ">: " + this.f22180c;
            default:
                return super.toString();
        }
    }

    public C5464C(C5511a c5511a, String str, Object[] objArr) {
        c5511a.getClass();
        this.f22179b = c5511a.m9128T();
        this.f22180c = String.format(str, objArr);
    }

    public C5464C(String str, String str2) {
        this.f22179b = str;
        this.f22180c = str2;
    }
}
