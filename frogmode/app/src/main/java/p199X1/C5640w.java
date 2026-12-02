package p199X1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import java.util.concurrent.Executor;
import p003A2.RunnableC0045N;
import p070I0.AbstractC1588b;
import p109M4.C3057n0;
import p172U1.C4681d;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p270f2.C7103O;
import p288h2.C7541b;
import p297i2.C7752b;
import p300i5.EnumC8050b;
import p304j$.util.Objects;
import p396t3.C11028L0;
import p403u3.C11256B;
import p436y3.C12082Q;

/* renamed from: X1.w */
/* loaded from: classes3.dex */
public final class C5640w extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ int f22524a;

    /* renamed from: b */
    public final /* synthetic */ Object f22525b;

    public /* synthetic */ C5640w(int i8, Object obj) {
        this.f22524a = i8;
        this.f22525b = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        KeyEvent keyEvent;
        switch (this.f22524a) {
            case 0:
                ((Executor) ((C5641x) this.f22525b).f22529c).execute(new RunnableC0045N(this, 18, context));
                break;
            case 1:
                if (!isInitialStickyBroadcast()) {
                    C7103O c7103o = (C7103O) this.f22525b;
                    c7103o.m12439a(C7752b.m13377c(context, intent, (C4681d) c7103o.f28575j, (C5179E) c7103o.f28574i));
                    break;
                }
                break;
            case 2:
                if (AbstractC5444k.m9023c(intent != null ? intent.getAction() : null, "android.media.AUDIO_BECOMING_NOISY")) {
                    C3057n0.f11008a.m5415e("EmbedWebView audio becoming noisy; pausing");
                    ((InterfaceC5042c) ((InterfaceC5122Z) this.f22525b).getValue()).mo350c(EnumC8050b.f33888n);
                    break;
                }
                break;
            case 3:
                ((AbstractC1588b) this.f22525b).mo3521m();
                break;
            case 4:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null) {
                    ((C11256B) ((C7541b) ((C11028L0) this.f22525b).f46877l.f47927o).f31039m).f47879a.dispatchMediaButtonEvent(keyEvent);
                    break;
                }
                break;
            default:
                ((C12082Q) this.f22525b).m19286a();
                break;
        }
    }
}
