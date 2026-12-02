package p300i5;

import androidx.compose.foundation.layout.AbstractC6075a;
import com.anilili.data.model.StreamItem;
import p017C.C0404d;
import p041E6.C0900B;
import p125O4.C3374e0;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p342n0.C10257p;

/* renamed from: i5.x7 */
/* loaded from: classes3.dex */
public final class C8278x7 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C7851F6 f35683m;

    /* renamed from: n */
    public final /* synthetic */ boolean f35684n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f35685o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f35686p;

    /* renamed from: q */
    public final /* synthetic */ C3374e0 f35687q;

    /* renamed from: r */
    public final /* synthetic */ boolean f35688r;

    /* renamed from: s */
    public final /* synthetic */ boolean f35689s;

    /* renamed from: t */
    public final /* synthetic */ StreamItem f35690t;

    /* renamed from: u */
    public final /* synthetic */ boolean f35691u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f35692v;

    /* renamed from: w */
    public final /* synthetic */ C10257p f35693w;

    /* renamed from: x */
    public final /* synthetic */ C10257p f35694x;

    /* renamed from: y */
    public final /* synthetic */ C3679c f35695y;

    public C8278x7(C7851F6 c7851f6, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C3374e0 c3374e0, boolean z9, boolean z10, StreamItem streamItem, boolean z11, InterfaceC5040a interfaceC5040a3, C10257p c10257p, C10257p c10257p2, C3679c c3679c) {
        this.f35683m = c7851f6;
        this.f35684n = z8;
        this.f35685o = interfaceC5040a;
        this.f35686p = interfaceC5040a2;
        this.f35687q = c3374e0;
        this.f35688r = z9;
        this.f35689s = z10;
        this.f35690t = streamItem;
        this.f35691u = z11;
        this.f35692v = interfaceC5040a3;
        this.f35693w = c10257p;
        this.f35694x = c10257p2;
        this.f35695y = c3679c;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z8 = this.f35690t != null;
            C7735n c7735n = C7735n.f31624m;
            C3679c c3679c = this.f35695y;
            AbstractC7985T7.m13661o(this.f35683m, this.f35684n, this.f35685o, this.f35686p, this.f35687q, this.f35688r, this.f35689s, z8, this.f35691u, this.f35692v, this.f35693w, this.f35694x, AbstractC6075a.m10200k(c7735n, c3679c.m6840b(), 12, c3679c.m6840b(), 6), c5155q, 32768, 54, 0);
        }
        return C0900B.f3255a;
    }
}
