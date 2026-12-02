package p251d;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.EnumC6223p;
import androidx.lifecycle.InterfaceC6230w;
import java.util.Iterator;
import java.util.ListIterator;
import p017C.C0399L;
import p050F6.C1144m;
import p070I0.C1633q;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;

/* renamed from: d.J */
/* loaded from: classes.dex */
public final class C6786J {

    /* renamed from: a */
    public final Runnable f27221a;

    /* renamed from: b */
    public final C1144m f27222b = new C1144m();

    /* renamed from: c */
    public AbstractC6778B f27223c;

    /* renamed from: d */
    public final OnBackInvokedCallback f27224d;

    /* renamed from: e */
    public OnBackInvokedDispatcher f27225e;

    /* renamed from: f */
    public boolean f27226f;

    /* renamed from: g */
    public boolean f27227g;

    public C6786J(Runnable runnable) {
        this.f27221a = runnable;
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 33) {
            this.f27224d = i8 >= 34 ? C6783G.f27214a.m12110a(new C6779C(this, 0), new C6779C(this, 1), new C6780D(this, 0), new C6780D(this, 1)) : C6781E.f27209a.m12107a(new C0399L(19, this));
        }
    }

    /* renamed from: a */
    public final void m12111a(InterfaceC6230w interfaceC6230w, AbstractC6778B abstractC6778B) {
        AbstractC5444k.m9028h(interfaceC6230w, "owner");
        AbstractC5444k.m9028h(abstractC6778B, "onBackPressedCallback");
        AbstractC2997b mo3697h = interfaceC6230w.mo3697h();
        if (mo3697h.mo5283b() == EnumC6223p.f24876m) {
            return;
        }
        abstractC6778B.f27203b.add(new C6784H(this, mo3697h, abstractC6778B));
        m12115e();
        abstractC6778B.f27204c = new C1633q(0, this, C6786J.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* renamed from: b */
    public final void m12112b() {
        AbstractC6778B abstractC6778B;
        AbstractC6778B abstractC6778B2 = this.f27223c;
        if (abstractC6778B2 == null) {
            C1144m c1144m = this.f27222b;
            ListIterator listIterator = c1144m.listIterator(c1144m.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC6778B = 0;
                    break;
                } else {
                    abstractC6778B = listIterator.previous();
                    if (((AbstractC6778B) abstractC6778B).f27202a) {
                        break;
                    }
                }
            }
            abstractC6778B2 = abstractC6778B;
        }
        this.f27223c = null;
        if (abstractC6778B2 != null) {
            abstractC6778B2.mo3597a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* renamed from: c */
    public final void m12113c() {
        AbstractC6778B abstractC6778B;
        AbstractC6778B abstractC6778B2 = this.f27223c;
        if (abstractC6778B2 == null) {
            C1144m c1144m = this.f27222b;
            ListIterator listIterator = c1144m.listIterator(c1144m.mo2246a());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    abstractC6778B = 0;
                    break;
                } else {
                    abstractC6778B = listIterator.previous();
                    if (((AbstractC6778B) abstractC6778B).f27202a) {
                        break;
                    }
                }
            }
            abstractC6778B2 = abstractC6778B;
        }
        this.f27223c = null;
        if (abstractC6778B2 != null) {
            abstractC6778B2.mo3598b();
        } else {
            this.f27221a.run();
        }
    }

    /* renamed from: d */
    public final void m12114d(boolean z8) {
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f27225e;
        OnBackInvokedCallback onBackInvokedCallback = this.f27224d;
        if (onBackInvokedDispatcher == null || onBackInvokedCallback == null) {
            return;
        }
        C6781E c6781e = C6781E.f27209a;
        if (z8 && !this.f27226f) {
            c6781e.m12108b(onBackInvokedDispatcher, 0, onBackInvokedCallback);
            this.f27226f = true;
        } else {
            if (z8 || !this.f27226f) {
                return;
            }
            c6781e.m12109c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f27226f = false;
        }
    }

    /* renamed from: e */
    public final void m12115e() {
        boolean z8 = this.f27227g;
        boolean z9 = false;
        C1144m c1144m = this.f27222b;
        if (!(c1144m != null) || !c1144m.isEmpty()) {
            Iterator it = c1144m.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((AbstractC6778B) it.next()).f27202a) {
                    z9 = true;
                    break;
                }
            }
        }
        this.f27227g = z9;
        if (z9 == z8 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        m12114d(z9);
    }
}
