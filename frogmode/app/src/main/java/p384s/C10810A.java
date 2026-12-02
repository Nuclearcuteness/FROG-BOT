package p384s;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p243c0.C6445c;
import p259d7.C6903n;

/* renamed from: s.A */
/* loaded from: classes3.dex */
public final class C10810A extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public C6445c f46000o;

    /* renamed from: p */
    public C10812C f46001p;

    /* renamed from: q */
    public long[] f46002q;

    /* renamed from: r */
    public int f46003r;

    /* renamed from: s */
    public int f46004s;

    /* renamed from: t */
    public int f46005t;

    /* renamed from: u */
    public int f46006u;

    /* renamed from: v */
    public long f46007v;

    /* renamed from: w */
    public int f46008w;

    /* renamed from: x */
    public /* synthetic */ InterfaceC2717d f46009x;

    /* renamed from: y */
    public final /* synthetic */ C10812C f46010y;

    /* renamed from: z */
    public final /* synthetic */ C6445c f46011z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10810A(C10812C c10812c, C6445c c6445c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f46010y = c10812c;
        this.f46011z = c6445c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10810A) mo4m((InterfaceC2717d) obj2, (C6903n) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10810A c10810a = new C10810A(this.f46010y, this.f46011z, interfaceC2717d);
        c10810a.f46009x = (InterfaceC2717d) obj;
        return c10810a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0067  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:14:0x009e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0052 -> B:6:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006e -> B:5:0x0093). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C6903n c6903n;
        C10812C c10812c;
        long[] jArr;
        int length;
        C6445c c6445c;
        int i8;
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f46008w;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            c6903n = (C6903n) this.f46009x;
            c10812c = this.f46010y;
            jArr = c10812c.f46014a;
            length = jArr.length - 2;
            if (length >= 0) {
                c6445c = this.f46011z;
                i8 = 0;
                j8 = jArr[i8];
                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i8 != length) {
                }
            }
            return C0900B.f3255a;
        }
        if (i9 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i10 = this.f46006u;
        int i11 = this.f46005t;
        long j9 = this.f46007v;
        int i12 = this.f46004s;
        int i13 = this.f46003r;
        long[] jArr2 = this.f46002q;
        C10812C c10812c2 = this.f46001p;
        C6445c c6445c2 = this.f46000o;
        C6903n c6903n2 = (C6903n) this.f46009x;
        AbstractC4759u.m7881Y(obj);
        j9 >>= 8;
        i10++;
        if (i10 < i11) {
            if (i11 == 8) {
                length = i13;
                jArr = jArr2;
                c10812c = c10812c2;
                c6903n = c6903n2;
                i8 = i12;
                c6445c = c6445c2;
                if (i8 != length) {
                    i8++;
                    j8 = jArr[i8];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        c6903n2 = c6903n;
                        i10 = 0;
                        c10812c2 = c10812c;
                        jArr2 = jArr;
                        i11 = 8 - ((~(i8 - length)) >>> 31);
                        c6445c2 = c6445c;
                        i12 = i8;
                        i13 = length;
                        j9 = j8;
                        if (i10 < i11) {
                            if ((255 & j9) < 128) {
                                int i14 = (i12 << 3) + i10;
                                c6445c2.f25976n = i14;
                                Object obj2 = c10812c2.f46015b[i14];
                                this.f46009x = c6903n2;
                                this.f46000o = c6445c2;
                                this.f46001p = c10812c2;
                                this.f46002q = jArr2;
                                this.f46003r = i13;
                                this.f46004s = i12;
                                this.f46007v = j9;
                                this.f46005t = i11;
                                this.f46006u = i10;
                                this.f46008w = 1;
                                c6903n2.m12197d(obj2, this);
                                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                                return enumC2975a;
                            }
                            j9 >>= 8;
                            i10++;
                            if (i10 < i11) {
                            }
                        }
                    }
                    if (i8 != length) {
                    }
                }
            }
            return C0900B.f3255a;
        }
    }
}
