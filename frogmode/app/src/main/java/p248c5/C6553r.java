package p248c5;

import android.view.KeyEvent;
import com.anilili.data.model.Media;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10108l;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p442z0.C12294b;

/* renamed from: c5.r */
/* loaded from: classes3.dex */
public final class C6553r implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ Media f26481m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f26482n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f26483o;

    /* renamed from: p */
    public final /* synthetic */ C6542g f26484p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f26485q;

    public C6553r(Media media, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, C6542g c6542g, InterfaceC5040a interfaceC5040a2) {
        this.f26481m = media;
        this.f26482n = interfaceC5040a;
        this.f26483o = interfaceC5042c;
        this.f26484p = c6542g;
        this.f26485q = interfaceC5040a2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (p442z0.C12293a.m19504a(r3, p442z0.C12293a.f51931d) != false) goto L13;
     */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        KeyEvent keyEvent = ((C12294b) obj).f51955a;
        AbstractC5444k.m9028h(keyEvent, "event");
        if (AbstractC12295c.m19546w(keyEvent) != 2) {
            return Boolean.FALSE;
        }
        boolean z8 = false;
        boolean z9 = keyEvent.getRepeatCount() > 0;
        long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
        boolean m19504a = C12293a.m19504a(m16107J, C12293a.f51932e);
        Media media = this.f26481m;
        if (!m19504a) {
            boolean m19504a2 = C12293a.m19504a(m16107J, C12293a.f51933f);
            InterfaceC5042c interfaceC5042c = this.f26483o;
            if (m19504a2) {
                if (!z9 && media != null) {
                    interfaceC5042c.mo350c(media);
                }
            } else if (C12293a.m19504a(m16107J, C12293a.f51934g) || C12293a.m19504a(m16107J, C12293a.f51946s) || C12293a.m19504a(m16107J, C12293a.f51927I)) {
                if (!z9) {
                    if (media != null) {
                        interfaceC5042c.mo350c(media);
                    } else if (this.f26484p.f26435d != null) {
                        this.f26485q.mo15a();
                    }
                }
            }
        } else if (!z9 && media != null) {
            this.f26482n.mo15a();
        }
        z8 = true;
        return Boolean.valueOf(z8);
    }
}
