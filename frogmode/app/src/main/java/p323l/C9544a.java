package p323l;

import android.graphics.drawable.Animatable;
import p132P3.C3497e;
import p244c1.AbstractC6456k;

/* renamed from: l.a */
/* loaded from: classes3.dex */
public final class C9544a extends AbstractC6456k {

    /* renamed from: a */
    public final /* synthetic */ int f40202a;

    /* renamed from: b */
    public final Animatable f40203b;

    public /* synthetic */ C9544a(Animatable animatable, int i8) {
        this.f40202a = i8;
        this.f40203b = animatable;
    }

    @Override // p244c1.AbstractC6456k
    /* renamed from: A */
    public final void mo11143A() {
        switch (this.f40202a) {
            case 0:
                this.f40203b.start();
                break;
            default:
                ((C3497e) this.f40203b).start();
                break;
        }
    }

    @Override // p244c1.AbstractC6456k
    /* renamed from: B */
    public final void mo11144B() {
        switch (this.f40202a) {
            case 0:
                this.f40203b.stop();
                break;
            default:
                ((C3497e) this.f40203b).stop();
                break;
        }
    }
}
