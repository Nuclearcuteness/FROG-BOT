package p026D;

import androidx.appcompat.widget.ActionBarContextView;
import p394t1.InterfaceC10921Q;

/* renamed from: D.a */
/* loaded from: classes3.dex */
public final class C0493a implements InterfaceC10921Q {

    /* renamed from: m */
    public int f1756m;

    /* renamed from: n */
    public boolean f1757n;

    /* renamed from: o */
    public Object f1758o;

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: a */
    public void mo1264a() {
        if (this.f1757n) {
            return;
        }
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.f1758o;
        actionBarContextView.f24176r = null;
        super/*android.view.ViewGroup*/.setVisibility(this.f1756m);
    }

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: b */
    public void mo1265b() {
        this.f1757n = true;
    }

    @Override // p394t1.InterfaceC10921Q
    /* renamed from: d */
    public void mo1266d() {
        super/*android.view.ViewGroup*/.setVisibility(0);
        this.f1757n = false;
    }
}
