package p071I1;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import androidx.lifecycle.C6208c0;
import androidx.lifecycle.InterfaceC6210d0;
import com.anilili.MainActivity;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p106M1.AbstractC2997b;
import p174U3.AbstractC4759u;
import p251d.C6786J;
import p251d.C6801k;
import p251d.InterfaceC6788L;
import p276g.InterfaceC7338i;

/* renamed from: I1.x */
/* loaded from: classes.dex */
public final class C1713x extends AbstractC4759u implements InterfaceC6210d0, InterfaceC6788L, InterfaceC7338i, InterfaceC1761g, InterfaceC1680S {

    /* renamed from: n */
    public final MainActivity f6092n;

    /* renamed from: o */
    public final MainActivity f6093o;

    /* renamed from: p */
    public final Handler f6094p;

    /* renamed from: q */
    public final C1676N f6095q;

    /* renamed from: r */
    public final /* synthetic */ MainActivity f6096r;

    public C1713x(MainActivity mainActivity) {
        this.f6096r = mainActivity;
        Handler handler = new Handler();
        this.f6092n = mainActivity;
        this.f6093o = mainActivity;
        this.f6094p = handler;
        this.f6095q = new C1676N();
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: O */
    public final View mo3730O(int i8) {
        return this.f6096r.findViewById(i8);
    }

    @Override // p174U3.AbstractC4759u
    /* renamed from: P */
    public final boolean mo3731P() {
        Window window = this.f6096r.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    @Override // p251d.InterfaceC6788L
    /* renamed from: a */
    public final C6786J mo3759a() {
        return this.f6096r.mo3759a();
    }

    @Override // p073I3.InterfaceC1761g
    /* renamed from: b */
    public final C1760f mo3691b() {
        return (C1760f) this.f6096r.f27271p.f936c;
    }

    @Override // p276g.InterfaceC7338i
    /* renamed from: f */
    public final C6801k mo3760f() {
        return this.f6096r.f27276u;
    }

    @Override // androidx.lifecycle.InterfaceC6210d0
    /* renamed from: g */
    public final C6208c0 mo3696g() {
        return this.f6096r.mo3696g();
    }

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        return this.f6096r.f26529H;
    }

    @Override // p071I1.InterfaceC1680S
    /* renamed from: c */
    public final void mo3604c() {
    }
}
