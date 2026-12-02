package p070I0;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.p231ui.platform.DragAndDropModifierOnDragListener$modifier$1;
import p009B0.C0297n;
import p009B0.C0298o;
import p062H0.AbstractC1368Y;
import p070I0.ViewOnDragListenerC1531C0;
import p189W0.C5179E;
import p195W6.C5453t;
import p244c1.AbstractC6463r;
import p295i0.AbstractC7737p;
import p324l0.C9552c;
import p324l0.InterfaceC9550a;
import p384s.C10821a;
import p384s.C10826f;

/* renamed from: I0.C0 */
/* loaded from: classes.dex */
public final class ViewOnDragListenerC1531C0 implements View.OnDragListener, InterfaceC9550a {

    /* renamed from: a */
    public final C9552c f5382a = new C9552c();

    /* renamed from: b */
    public final C10826f f5383b = new C10826f(0);

    /* renamed from: c */
    public final DragAndDropModifierOnDragListener$modifier$1 f5384c = new AbstractC1368Y() { // from class: androidx.compose.ui.platform.DragAndDropModifierOnDragListener$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return ViewOnDragListenerC1531C0.this.f5382a.hashCode();
        }

        @Override // p062H0.AbstractC1368Y
        /* renamed from: i */
        public final AbstractC7737p mo2971i() {
            return ViewOnDragListenerC1531C0.this.f5382a;
        }

        @Override // p062H0.AbstractC1368Y
        /* renamed from: o */
        public final /* bridge */ /* synthetic */ void mo2972o(AbstractC7737p abstractC7737p) {
        }
    };

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C5179E c5179e = new C5179E(21, dragEvent);
        int action = dragEvent.getAction();
        C9552c c9552c = this.f5382a;
        switch (action) {
            case 1:
                C5453t c5453t = new C5453t();
                AbstractC6463r.m11202v(c9552c, new C0297n(c5179e, c9552c, c5453t));
                boolean z8 = c5453t.f22109m;
                C10826f c10826f = this.f5383b;
                c10826f.getClass();
                C10821a c10821a = new C10821a(c10826f);
                while (c10821a.hasNext()) {
                    ((C9552c) c10821a.next()).m15829C0(c5179e);
                }
                break;
            case 2:
                c9552c.m15828B0(c5179e);
                break;
            case 4:
                AbstractC6463r.m11202v(c9552c, new C0298o(2, c5179e));
                break;
            case 5:
                c9552c.m15831z0(c5179e);
                break;
            case 6:
                c9552c.m15827A0(c5179e);
                break;
        }
        return false;
    }
}
