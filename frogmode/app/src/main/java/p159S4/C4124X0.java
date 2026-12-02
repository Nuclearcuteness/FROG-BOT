package p159S4;

import android.content.Context;
import android.text.format.Formatter;
import android.view.View;
import android.widget.Toast;
import androidx.mediarouter.app.C6252b;
import com.frogmode.skeleton.R;
import p041E6.C0900B;
import p049F5.AbstractC1093a;
import p082J4.AbstractC1922p;
import p082J4.C1907a;
import p100L4.C2880c2;
import p125O4.C3302N;
import p125O4.C3355a1;
import p125O4.C3467y0;
import p166T3.C4503d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p300i5.C8028Y5;
import p341n.C10231c;

/* renamed from: S4.X0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4124X0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15240m;

    /* renamed from: n */
    public final /* synthetic */ Context f15241n;

    public /* synthetic */ C4124X0(Context context, int i8) {
        this.f15240m = i8;
        this.f15241n = context;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Long l8;
        C0900B c0900b = C0900B.f3255a;
        final Context context = this.f15241n;
        switch (this.f15240m) {
            case 0:
                C4095N0 c4095n0 = (C4095N0) obj;
                AbstractC5444k.m9028h(c4095n0, "target");
                C3467y0 c3467y0 = C3467y0.f12539a;
                String str = c4095n0.f15015b;
                c3467y0.m6277w(context, str);
                C3355a1 c3355a1 = C3355a1.f12085a;
                C3355a1.m5973c(context, str);
                return c0900b;
            case 1:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "problem");
                Toast.makeText(context, str2, 1).show();
                return c0900b;
            case 2:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5159d0(C2880c2.f10347y2, booleanValue, C2880c2.f10324u);
                C4503d c4503d = C1907a.f6882a;
                C1907a.m3941b(context, booleanValue);
                if (booleanValue) {
                    AbstractC1922p.m3962b(context);
                    C1907a.m3940a(context);
                }
                return c0900b;
            case 3:
                C3302N c3302n = (C3302N) obj;
                if (c3302n == null || (l8 = c3302n.f11866d) == null) {
                    return null;
                }
                return AbstractC5147m.m8442m(Formatter.formatFileSize(context, l8.longValue()), " free");
            default:
                Context context2 = (Context) obj;
                AbstractC5444k.m9028h(context2, "ctx");
                C6252b c6252b = new C6252b(new C10231c(context2, R.style.Theme_MiruroNative_MediaRouter));
                c6252b.setDialogFactory(new C8028Y5());
                try {
                    AbstractC1093a.m2204a(context2, c6252b);
                } catch (Throwable th) {
                    AbstractC4759u.m7903z(th);
                }
                c6252b.setOnLongClickListener(new View.OnLongClickListener() { // from class: i5.g
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        AbstractC8150l.m13771b(context);
                        return true;
                    }
                });
                return c6252b;
        }
    }
}
