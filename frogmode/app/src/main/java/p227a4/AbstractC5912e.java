package p227a4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import p166T3.C4521v;
import p247c4.C6507p;

/* renamed from: a4.e */
/* loaded from: classes.dex */
public abstract class AbstractC5912e extends AbstractC5914g {

    /* renamed from: f */
    public final C5911d f23360f;

    public AbstractC5912e(Context context, C6507p c6507p) {
        super(context, c6507p);
        this.f23360f = new C5911d(0, this);
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: e */
    public final void mo9788e() {
        String str;
        C4521v m7575e = C4521v.m7575e();
        str = AbstractC5913f.f23361a;
        m7575e.m7577a(str, getClass().getSimpleName().concat(": registering receiver"));
        ((Context) this.f23363b).registerReceiver(this.f23360f, mo9784g());
    }

    @Override // p227a4.AbstractC5914g
    /* renamed from: f */
    public final void mo9789f() {
        String str;
        C4521v m7575e = C4521v.m7575e();
        str = AbstractC5913f.f23361a;
        m7575e.m7577a(str, getClass().getSimpleName().concat(": unregistering receiver"));
        ((Context) this.f23363b).unregisterReceiver(this.f23360f);
    }

    /* renamed from: g */
    public abstract IntentFilter mo9784g();

    /* renamed from: h */
    public abstract void mo9785h(Intent intent);
}
