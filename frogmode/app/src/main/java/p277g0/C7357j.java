package p277g0;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p259d7.C6903n;

/* renamed from: g0.j */
/* loaded from: classes3.dex */
public final class C7357j extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int[] f30168o;

    /* renamed from: p */
    public int f30169p;

    /* renamed from: q */
    public int f30170q;

    /* renamed from: r */
    public int f30171r;

    /* renamed from: s */
    public /* synthetic */ InterfaceC2717d f30172s;

    /* renamed from: t */
    public final /* synthetic */ C7358k f30173t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7357j(C7358k c7358k, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f30173t = c7358k;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7357j) mo4m((InterfaceC2717d) obj2, (C6903n) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7357j c7357j = new C7357j(this.f30173t, interfaceC2717d);
        c7357j.f30172s = (InterfaceC2717d) obj;
        return c7357j;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00a5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x00aa -> B:7:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0084 -> B:19:0x009a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        long j8;
        C6903n c6903n;
        int[] iArr;
        int length;
        int i8;
        C6903n c6903n2;
        int i9;
        C6903n c6903n3;
        int i10;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f30171r;
        C7358k c7358k = this.f30173t;
        long j9 = c7358k.f30175m;
        int i12 = c7358k.f30177o;
        long j10 = c7358k.f30176n;
        if (i11 == 0) {
            j8 = 0;
            AbstractC4759u.m7881Y(obj);
            c6903n = (C6903n) this.f30172s;
            iArr = c7358k.f30178p;
            if (iArr != null) {
                length = iArr.length;
                i8 = 0;
            }
            if (j10 != j8) {
                c6903n2 = c6903n;
                i9 = 0;
                if (i9 >= 64) {
                }
            }
            if (j9 != j8) {
            }
            return C0900B.f3255a;
        }
        if (i11 == 1) {
            length = this.f30170q;
            int i13 = this.f30169p;
            j8 = 0;
            iArr = this.f30168o;
            c6903n = (C6903n) this.f30172s;
            AbstractC4759u.m7881Y(obj);
            i8 = i13 + 1;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = this.f30169p;
                c6903n3 = (C6903n) this.f30172s;
                AbstractC4759u.m7881Y(obj);
                j8 = 0;
                i10++;
                if (i10 < 64) {
                    if (((1 << i10) & j9) != j8) {
                        Integer num = new Integer(64 + i10 + i12);
                        this.f30172s = c6903n3;
                        this.f30168o = null;
                        this.f30169p = i10;
                        this.f30171r = 3;
                        c6903n3.m12197d(num, this);
                        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                        return enumC2975a;
                    }
                    i10++;
                    if (i10 < 64) {
                    }
                }
                return C0900B.f3255a;
            }
            i9 = this.f30169p;
            c6903n2 = (C6903n) this.f30172s;
            AbstractC4759u.m7881Y(obj);
            j8 = 0;
            i9++;
            if (i9 >= 64) {
                c6903n = c6903n2;
                if (j9 != j8) {
                    c6903n3 = c6903n;
                    i10 = 0;
                    if (i10 < 64) {
                    }
                }
                return C0900B.f3255a;
            }
            if (((1 << i9) & j10) != j8) {
                Integer num2 = new Integer(i12 + i9);
                this.f30172s = c6903n2;
                this.f30168o = null;
                this.f30169p = i9;
                this.f30171r = 2;
                c6903n2.m12197d(num2, this);
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                return enumC2975a;
            }
            i9++;
            if (i9 >= 64) {
            }
        }
        if (i8 < length) {
            Integer num3 = new Integer(iArr[i8]);
            this.f30172s = c6903n;
            this.f30168o = iArr;
            this.f30169p = i8;
            this.f30170q = length;
            this.f30171r = 1;
            c6903n.m12197d(num3, this);
            return enumC2975a;
        }
        if (j10 != j8) {
        }
        if (j9 != j8) {
        }
        return C0900B.f3255a;
    }
}
