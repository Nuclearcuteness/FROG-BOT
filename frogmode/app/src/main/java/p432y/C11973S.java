package p432y;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;

/* renamed from: y.S */
/* loaded from: classes3.dex */
public final class C11973S extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5457x f50581q;

    /* renamed from: r */
    public C5457x f50582r;

    /* renamed from: s */
    public int f50583s;

    /* renamed from: t */
    public /* synthetic */ Object f50584t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC11975T f50585u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11973S(AbstractC11975T abstractC11975T, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50585u = abstractC11975T;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11973S) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11973S c11973s = new C11973S(this.f50585u, interfaceC2717d);
        c11973s.f50584t = obj;
        return c11973s;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ac, code lost:
    
        if (r3.mo19176F0(r7, r6) != r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00dc, code lost:
    
        if (p432y.AbstractC11975T.m19197B0(r3, r6) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ea, code lost:
    
        if (p432y.AbstractC11975T.m19197B0(r3, r6) != r0) goto L12;
     */
    /* JADX WARN: Path cross not found for [B:30:0x00cd, B:27:0x00b5], limit reached: 56 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ed  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0086 -> B:8:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00c7 -> B:8:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00cf -> B:8:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00dc -> B:8:0x005a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ea -> B:7:0x002a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C5457x c5457x;
        C5457x c5457x2;
        C5457x c5457x3;
        InterfaceC7631D interfaceC7631D2;
        InterfaceC7631D interfaceC7631D3;
        AbstractC12044v abstractC12044v;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50583s;
        AbstractC11975T abstractC11975T = this.f50585u;
        switch (i8) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                interfaceC7631D = (InterfaceC7631D) this.f50584t;
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                    c5457x = new C5457x();
                    C8947e c8947e = abstractC11975T.f50596F;
                    if (c8947e != null) {
                        this.f50584t = interfaceC7631D;
                        this.f50581q = c5457x;
                        this.f50582r = c5457x;
                        this.f50583s = 1;
                        obj = c8947e.mo14930d(this);
                        if (obj != enumC2975a) {
                            c5457x2 = c5457x;
                            abstractC12044v = (AbstractC12044v) obj;
                            c5457x.f22113m = abstractC12044v;
                            obj2 = c5457x2.f22113m;
                            if (obj2 instanceof C12040t) {
                                this.f50584t = interfaceC7631D;
                                this.f50581q = c5457x2;
                                this.f50582r = null;
                                this.f50583s = 2;
                                if (AbstractC11975T.m19198C0(abstractC11975T, (C12040t) obj2, this) != enumC2975a) {
                                    c5457x3 = c5457x2;
                                    interfaceC7631D2 = interfaceC7631D;
                                    C11970Q c11970q = new C11970Q(c5457x3, abstractC11975T, null);
                                    this.f50584t = interfaceC7631D2;
                                    this.f50581q = c5457x3;
                                    this.f50583s = 3;
                                    break;
                                }
                            }
                            if (AbstractC7635F.m13242w(interfaceC7631D)) {
                                return C0900B.f3255a;
                            }
                        }
                        return enumC2975a;
                    }
                    c5457x2 = c5457x;
                    abstractC12044v = null;
                    c5457x.f22113m = abstractC12044v;
                    obj2 = c5457x2.f22113m;
                    if (obj2 instanceof C12040t) {
                    }
                    if (AbstractC7635F.m13242w(interfaceC7631D)) {
                    }
                }
            case 1:
                c5457x = this.f50582r;
                c5457x2 = this.f50581q;
                interfaceC7631D = (InterfaceC7631D) this.f50584t;
                AbstractC4759u.m7881Y(obj);
                abstractC12044v = (AbstractC12044v) obj;
                c5457x.f22113m = abstractC12044v;
                obj2 = c5457x2.f22113m;
                if (obj2 instanceof C12040t) {
                }
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                }
                break;
            case 2:
                c5457x3 = this.f50581q;
                interfaceC7631D2 = (InterfaceC7631D) this.f50584t;
                AbstractC4759u.m7881Y(obj);
                C11970Q c11970q2 = new C11970Q(c5457x3, abstractC11975T, null);
                this.f50584t = interfaceC7631D2;
                this.f50581q = c5457x3;
                this.f50583s = 3;
                break;
            case 3:
                c5457x3 = this.f50581q;
                interfaceC7631D2 = (InterfaceC7631D) this.f50584t;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (CancellationException unused) {
                    interfaceC7631D3 = interfaceC7631D2;
                    this.f50584t = interfaceC7631D3;
                    this.f50581q = null;
                    this.f50583s = 6;
                    break;
                }
                interfaceC7631D = interfaceC7631D2;
                try {
                } catch (CancellationException unused2) {
                    interfaceC7631D3 = interfaceC7631D;
                    this.f50584t = interfaceC7631D3;
                    this.f50581q = null;
                    this.f50583s = 6;
                }
                Object obj3 = c5457x3.f22113m;
                if (obj3 instanceof C12042u) {
                    AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type androidx.compose.foundation.gestures.DragEvent.DragStopped");
                    this.f50584t = interfaceC7631D;
                    this.f50581q = null;
                    this.f50583s = 4;
                    if (AbstractC11975T.m19199D0(abstractC11975T, (C12042u) obj3, this) == enumC2975a) {
                        return enumC2975a;
                    }
                    if (AbstractC7635F.m13242w(interfaceC7631D)) {
                    }
                } else {
                    if (obj3 instanceof C12036r) {
                        this.f50584t = interfaceC7631D;
                        this.f50581q = null;
                        this.f50583s = 5;
                        break;
                    }
                    if (AbstractC7635F.m13242w(interfaceC7631D)) {
                    }
                }
                break;
            case 4:
                interfaceC7631D3 = (InterfaceC7631D) this.f50584t;
                try {
                    AbstractC4759u.m7881Y(obj);
                } catch (CancellationException unused3) {
                    this.f50584t = interfaceC7631D3;
                    this.f50581q = null;
                    this.f50583s = 6;
                    break;
                }
                interfaceC7631D = interfaceC7631D3;
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                }
                break;
            case 5:
                interfaceC7631D3 = (InterfaceC7631D) this.f50584t;
                AbstractC4759u.m7881Y(obj);
                interfaceC7631D = interfaceC7631D3;
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                }
                break;
            case 6:
                interfaceC7631D3 = (InterfaceC7631D) this.f50584t;
                AbstractC4759u.m7881Y(obj);
                interfaceC7631D = interfaceC7631D3;
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
