package p206Y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p259d7.C6903n;
import p384s.C10812C;

/* renamed from: Y.e */
/* loaded from: classes3.dex */
public final class C5708e extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public Object[] f22633o;

    /* renamed from: p */
    public long[] f22634p;

    /* renamed from: q */
    public int f22635q;

    /* renamed from: r */
    public int f22636r;

    /* renamed from: s */
    public int f22637s;

    /* renamed from: t */
    public int f22638t;

    /* renamed from: u */
    public long f22639u;

    /* renamed from: v */
    public int f22640v;

    /* renamed from: w */
    public /* synthetic */ InterfaceC2717d f22641w;

    /* renamed from: x */
    public final /* synthetic */ C5709f f22642x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5708e(C5709f c5709f, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f22642x = c5709f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5708e) mo4m((InterfaceC2717d) obj2, (C6903n) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5708e c5708e = new C5708e(this.f22642x, interfaceC2717d);
        c5708e.f22641w = (InterfaceC2717d) obj;
        return c5708e;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:14:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0051 -> B:6:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x006b -> B:5:0x008a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C6903n c6903n;
        Object[] objArr;
        long[] jArr;
        int length;
        int i8;
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f22640v;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            c6903n = (C6903n) this.f22641w;
            C10812C c10812c = this.f22642x.f22643m;
            objArr = c10812c.f46015b;
            jArr = c10812c.f46014a;
            length = jArr.length - 2;
            if (length >= 0) {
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
        int i10 = this.f22638t;
        int i11 = this.f22637s;
        long j9 = this.f22639u;
        i8 = this.f22636r;
        int i12 = this.f22635q;
        long[] jArr2 = this.f22634p;
        Object[] objArr2 = this.f22633o;
        C6903n c6903n2 = (C6903n) this.f22641w;
        AbstractC4759u.m7881Y(obj);
        j9 >>= 8;
        i10++;
        if (i10 < i11) {
            if (i11 == 8) {
                length = i12;
                jArr = jArr2;
                objArr = objArr2;
                c6903n = c6903n2;
                if (i8 != length) {
                    i8++;
                    j8 = jArr[i8];
                    if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                        c6903n2 = c6903n;
                        i10 = 0;
                        jArr2 = jArr;
                        i12 = length;
                        i11 = 8 - ((~(i8 - length)) >>> 31);
                        objArr2 = objArr;
                        j9 = j8;
                        if (i10 < i11) {
                            if ((255 & j9) < 128) {
                                Object obj2 = objArr2[(i8 << 3) + i10];
                                this.f22641w = c6903n2;
                                this.f22633o = objArr2;
                                this.f22634p = jArr2;
                                this.f22635q = i12;
                                this.f22636r = i8;
                                this.f22639u = j9;
                                this.f22637s = i11;
                                this.f22638t = i10;
                                this.f22640v = 1;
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
