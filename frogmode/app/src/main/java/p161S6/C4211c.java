package p161S6;

/* renamed from: S6.c */
/* loaded from: classes3.dex */
public class C4211c {

    /* renamed from: c */
    public static final C4209a f15789c;

    /* renamed from: a */
    public final boolean f15790a;

    /* renamed from: b */
    public final boolean f15791b;

    static {
        EnumC4210b[] enumC4210bArr = EnumC4210b.f15788m;
        f15789c = new C4209a(false, false);
        new C4211c(true, false);
        new C4211c(false, true);
    }

    public C4211c(boolean z8, boolean z9) {
        EnumC4210b[] enumC4210bArr = EnumC4210b.f15788m;
        this.f15790a = z8;
        this.f15791b = z9;
        if (z8 && z9) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
