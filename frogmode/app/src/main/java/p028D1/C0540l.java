package p028D1;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.lifecycle.InterfaceC6211e;
import androidx.lifecycle.InterfaceC6230w;
import p106M1.AbstractC2997b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7692l0;

/* renamed from: D1.l */
/* loaded from: classes.dex */
public final class C0540l implements InterfaceC6211e {

    /* renamed from: m */
    public final /* synthetic */ int f1904m = 1;

    /* renamed from: n */
    public final AbstractC2997b f1905n;

    /* renamed from: o */
    public final Object f1906o;

    public C0540l(AbstractC2997b abstractC2997b, InterfaceC7692l0 interfaceC7692l0) {
        this.f1905n = abstractC2997b;
        this.f1906o = interfaceC7692l0;
    }

    /* renamed from: a */
    private final /* synthetic */ void m1343a(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: d */
    private final /* synthetic */ void m1344d(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: f */
    private final /* synthetic */ void m1345f(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: g */
    private final /* synthetic */ void m1346g(InterfaceC6230w interfaceC6230w) {
    }

    /* renamed from: h */
    private final /* synthetic */ void m1347h(InterfaceC6230w interfaceC6230w) {
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: b */
    public final void mo1348b(InterfaceC6230w interfaceC6230w) {
        switch (this.f1904m) {
            case 0:
                ((EmojiCompatInitializer) this.f1906o).getClass();
                (Build.VERSION.SDK_INT >= 28 ? AbstractC0531c.m1329a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0544p(0), 500L);
                this.f1905n.mo5286e(this);
                break;
            default:
                AbstractC5444k.m9028h(interfaceC6230w, "owner");
                break;
        }
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: c */
    public final void mo1349c(InterfaceC6230w interfaceC6230w) {
        switch (this.f1904m) {
            case 0:
                break;
            default:
                ((InterfaceC7692l0) this.f1906o).mo13203c(null);
                break;
        }
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: e */
    public final /* synthetic */ void mo1350e(InterfaceC6230w interfaceC6230w) {
        int i8 = this.f1904m;
        AbstractC5147m.m8432c(interfaceC6230w);
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: m */
    public final /* synthetic */ void mo1351m(InterfaceC6230w interfaceC6230w) {
        int i8 = this.f1904m;
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: q */
    public final void mo1352q(InterfaceC6230w interfaceC6230w) {
        switch (this.f1904m) {
            case 0:
                AbstractC5444k.m9028h(interfaceC6230w, "owner");
                break;
            default:
                AbstractC5444k.m9028h(interfaceC6230w, "owner");
                break;
        }
    }

    @Override // androidx.lifecycle.InterfaceC6211e
    /* renamed from: t */
    public final /* synthetic */ void mo1353t(InterfaceC6230w interfaceC6230w) {
        int i8 = this.f1904m;
    }

    public C0540l(EmojiCompatInitializer emojiCompatInitializer, AbstractC2997b abstractC2997b) {
        this.f1906o = emojiCompatInitializer;
        this.f1905n = abstractC2997b;
    }
}
