package p251d;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC6195S;
import androidx.lifecycle.C6232y;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6230w;
import com.frogmode.skeleton.R;
import p009B0.C0287d;
import p055G2.RunnableC1218c;
import p073I3.C1760f;
import p073I3.InterfaceC1761g;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;

/* renamed from: d.n */
/* loaded from: classes3.dex */
public class DialogC6804n extends Dialog implements InterfaceC6230w, InterfaceC6788L, InterfaceC1761g {

    /* renamed from: m */
    public C6232y f27282m;

    /* renamed from: n */
    public final C0287d f27283n;

    /* renamed from: o */
    public final C6786J f27284o;

    public DialogC6804n(Context context, int i8) {
        super(context, i8);
        this.f27283n = new C0287d(this);
        this.f27284o = new C6786J(new RunnableC1218c(12, this));
    }

    /* renamed from: c */
    public static void m12132c(DialogC6804n dialogC6804n) {
        AbstractC5444k.m9028h(dialogC6804n, "this$0");
        super.onBackPressed();
    }

    @Override // p251d.InterfaceC6788L
    /* renamed from: a */
    public final C6786J mo3759a() {
        return this.f27284o;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC5444k.m9028h(view, "view");
        m12133d();
        super.addContentView(view, layoutParams);
    }

    @Override // p073I3.InterfaceC1761g
    /* renamed from: b */
    public final C1760f mo3691b() {
        return (C1760f) this.f27283n.f936c;
    }

    /* renamed from: d */
    public final void m12133d() {
        Window window = getWindow();
        AbstractC5444k.m9025e(window);
        View decorView = window.getDecorView();
        AbstractC5444k.m9027g(decorView, "window!!.decorView");
        AbstractC6195S.m10582k(decorView, this);
        Window window2 = getWindow();
        AbstractC5444k.m9025e(window2);
        View decorView2 = window2.getDecorView();
        AbstractC5444k.m9027g(decorView2, "window!!.decorView");
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        AbstractC5444k.m9025e(window3);
        View decorView3 = window3.getDecorView();
        AbstractC5444k.m9027g(decorView3, "window!!.decorView");
        AbstractC5779a.m9572O(decorView3, this);
    }

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        C6232y c6232y = this.f27282m;
        if (c6232y != null) {
            return c6232y;
        }
        C6232y c6232y2 = new C6232y(this);
        this.f27282m = c6232y2;
        return c6232y2;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f27284o.m12113c();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            AbstractC5444k.m9027g(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            C6786J c6786j = this.f27284o;
            c6786j.getClass();
            c6786j.f27225e = onBackInvokedDispatcher;
            c6786j.m12114d(c6786j.f27227g);
        }
        this.f27283n.m645f(bundle);
        C6232y c6232y = this.f27282m;
        if (c6232y == null) {
            c6232y = new C6232y(this);
            this.f27282m = c6232y;
        }
        c6232y.m10603k(EnumC6222o.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        AbstractC5444k.m9027g(onSaveInstanceState, "super.onSaveInstanceState()");
        this.f27283n.m646g(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C6232y c6232y = this.f27282m;
        if (c6232y == null) {
            c6232y = new C6232y(this);
            this.f27282m = c6232y;
        }
        c6232y.m10603k(EnumC6222o.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        C6232y c6232y = this.f27282m;
        if (c6232y == null) {
            c6232y = new C6232y(this);
            this.f27282m = c6232y;
        }
        c6232y.m10603k(EnumC6222o.ON_DESTROY);
        this.f27282m = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i8) {
        m12133d();
        super.setContentView(i8);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        AbstractC5444k.m9028h(view, "view");
        m12133d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        AbstractC5444k.m9028h(view, "view");
        m12133d();
        super.setContentView(view, layoutParams);
    }
}
