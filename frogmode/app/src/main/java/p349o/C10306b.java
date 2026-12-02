package p349o;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p358p.AbstractViewOnTouchListenerC10482u0;
import p358p.C10445f;
import p358p.C10448g;
import p358p.C10454i;
import p358p.C10457j;

/* renamed from: o.b */
/* loaded from: classes3.dex */
public final class C10306b extends AbstractViewOnTouchListenerC10482u0 {

    /* renamed from: v */
    public final /* synthetic */ int f43999v = 0;

    /* renamed from: w */
    public final /* synthetic */ View f44000w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10306b(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f44000w = actionMenuItemView;
    }

    @Override // p358p.AbstractViewOnTouchListenerC10482u0
    /* renamed from: b */
    public final InterfaceC10301C mo16484b() {
        C10445f c10445f;
        switch (this.f43999v) {
            case 0:
                AbstractC10307c abstractC10307c = ((ActionMenuItemView) this.f44000w).f24135y;
                if (abstractC10307c == null || (c10445f = ((C10448g) abstractC10307c).f44454a.f44487F) == null) {
                    return null;
                }
                return c10445f.m16518a();
            default:
                C10445f c10445f2 = ((C10454i) this.f44000w).f44481p.f44486E;
                if (c10445f2 == null) {
                    return null;
                }
                return c10445f2.m16518a();
        }
    }

    @Override // p358p.AbstractViewOnTouchListenerC10482u0
    /* renamed from: c */
    public final boolean mo16485c() {
        InterfaceC10301C mo16484b;
        switch (this.f43999v) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f44000w;
                InterfaceC10316l interfaceC10316l = actionMenuItemView.f24133w;
                return interfaceC10316l != null && interfaceC10316l.mo10118b(actionMenuItemView.f24130t) && (mo16484b = mo16484b()) != null && mo16484b.mo16421a();
            default:
                ((C10454i) this.f44000w).f44481p.m16757l();
                return true;
        }
    }

    @Override // p358p.AbstractViewOnTouchListenerC10482u0
    /* renamed from: d */
    public boolean mo16486d() {
        switch (this.f43999v) {
            case 1:
                C10457j c10457j = ((C10454i) this.f44000w).f44481p;
                if (c10457j.f44488G != null) {
                    return false;
                }
                c10457j.m16755c();
                return true;
            default:
                return super.mo16486d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10306b(C10454i c10454i, C10454i c10454i2) {
        super(c10454i2);
        this.f44000w = c10454i;
    }
}
