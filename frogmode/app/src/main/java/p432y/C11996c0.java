package p432y;

import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.concurrent.CancellationException;
import p009B0.C0281L;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;

/* renamed from: y.c0 */
/* loaded from: classes3.dex */
public final class C11996c0 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f50647o;

    /* renamed from: p */
    public /* synthetic */ Object f50648p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC2723j f50649q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC3102h f50650r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C11996c0(InterfaceC2723j interfaceC2723j, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50649q = interfaceC2723j;
        this.f50650r = (AbstractC3102h) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11996c0) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.h, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11996c0 c11996c0 = new C11996c0(this.f50649q, this.f50650r, interfaceC2717d);
        c11996c0.f50648p = obj;
        return c11996c0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r9 != r0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r9 == r0) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0041 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006f  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v3, types: [B0.L, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [M6.h, V6.e] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0057 -> B:8:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x006c -> B:8:0x0028). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        C0281L c0281l2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        C0281L c0281l3 = this.f50647o;
        InterfaceC2723j interfaceC2723j = this.f50649q;
        try {
        } catch (CancellationException e3) {
            e = e3;
            if (AbstractC7635F.m13241v(interfaceC2723j)) {
                throw e;
            }
            this.f50648p = c0281l3;
            this.f50647o = 3;
            Object m11787l = AbstractC6581D.m11787l(c0281l3, this);
            c0281l2 = c0281l3;
        }
        if (c0281l3 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f50648p;
            if (AbstractC7635F.m13241v(interfaceC2723j)) {
            }
        } else {
            if (c0281l3 != 1) {
                if (c0281l3 == 2) {
                    C0281L c0281l4 = (C0281L) this.f50648p;
                    AbstractC4759u.m7881Y(obj);
                    c0281l2 = c0281l4;
                } else {
                    if (c0281l3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C0281L c0281l5 = (C0281L) this.f50648p;
                    AbstractC4759u.m7881Y(obj);
                    c0281l2 = c0281l5;
                }
                c0281l = c0281l2;
                if (AbstractC7635F.m13241v(interfaceC2723j)) {
                    return C0900B.f3255a;
                }
                try {
                } catch (CancellationException e8) {
                    c0281l3 = c0281l;
                    e = e8;
                    if (AbstractC7635F.m13241v(interfaceC2723j)) {
                    }
                }
                ?? r12 = this.f50650r;
                this.f50648p = c0281l;
                this.f50647o = 1;
                if (r12.mo3i(c0281l, this) != enumC2975a) {
                    c0281l3 = c0281l;
                    this.f50648p = c0281l3;
                    this.f50647o = 2;
                    Object m11787l2 = AbstractC6581D.m11787l(c0281l3, this);
                    c0281l2 = c0281l3;
                }
                return enumC2975a;
            }
            C0281L c0281l6 = (C0281L) this.f50648p;
            AbstractC4759u.m7881Y(obj);
            c0281l3 = c0281l6;
            this.f50648p = c0281l3;
            this.f50647o = 2;
            Object m11787l22 = AbstractC6581D.m11787l(c0281l3, this);
            c0281l2 = c0281l3;
        }
    }
}
