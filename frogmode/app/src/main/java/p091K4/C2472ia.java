package p091K4;

import android.webkit.WebView;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;

/* renamed from: K4.ia */
/* loaded from: classes3.dex */
public final class C2472ia extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8945q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f8946r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2472ia(InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8946r = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2472ia) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2472ia(this.f8946r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0045, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(250, r6) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002e, code lost:
    
        if (r7 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0045 -> B:16:0x001c). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8945q;
        if (i8 != 0) {
            if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
                String str = (String) obj;
                if (str != null && !AbstractC7049p.m12354c1(str)) {
                    return str;
                }
                this.f8945q = 2;
            } else if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        AbstractC4759u.m7881Y(obj);
        C2542na c2542na = C2542na.f9166a;
        WebView m4765i = C2542na.m4765i();
        if (m4765i == null) {
            return null;
        }
        this.f8945q = 1;
        obj = C2542na.m4762a(m4765i, this.f8946r, this);
    }
}
