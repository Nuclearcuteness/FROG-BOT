package p396t3;

import android.content.ClipData;
import android.content.ClipDescription;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.chromium.net.C10375b;
import p003A2.C0044M;
import p003A2.C0064d0;
import p172U1.AbstractC4686f0;
import p199X1.InterfaceC5627j;
import p339m6.C10162B;
import p358p.C10483v;
import p373q5.C10712i;
import p394t1.AbstractC10914J;
import p394t1.C10936d;
import p394t1.InterfaceC10934c;
import p405u5.C11314a;
import p405u5.EnumC11316c;
import p409v1.InterfaceC11455h;
import p411v3.C11478N;
import p411v3.C11513l0;
import p429x5.C11897g;
import p429x5.C11898h;
import p436y3.C12082Q;
import p436y3.ServiceConnectionC12080O;
import p438y5.C12270g;
import p438y5.InterfaceC12266c;
import p438y5.InterfaceC12267d;
import p447z5.InterfaceC12464b;

/* renamed from: t3.Y0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11053Y0 implements InterfaceC11079h1, InterfaceC11073f1, InterfaceC5627j, InterfaceC12464b {

    /* renamed from: m */
    public final /* synthetic */ int f46981m;

    /* renamed from: n */
    public final /* synthetic */ Object f46982n;

    public /* synthetic */ C11053Y0(int i8, Object obj) {
        this.f46981m = i8;
        this.f46982n = obj;
    }

    @Override // p396t3.InterfaceC11073f1
    /* renamed from: a */
    public void mo12533a(C11100o1 c11100o1, C11114t0 c11114t0) {
        ((InterfaceC5627j) this.f46982n).accept(c11100o1);
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        ((C11513l0) this.f46982n).mo10100i((C11478N) obj);
    }

    @Override // p447z5.InterfaceC12464b
    /* renamed from: b */
    public Object mo89b() {
        SQLiteDatabase m19488b;
        Object obj = this.f46982n;
        switch (this.f46981m) {
            case 7:
                C12270g c12270g = (C12270g) ((InterfaceC12266c) obj);
                c12270g.getClass();
                int i8 = C11314a.f48034e;
                C0064d0 c0064d0 = new C0064d0(9);
                c0064d0.f163n = null;
                c0064d0.f164o = new ArrayList();
                c0064d0.f165p = null;
                c0064d0.f166q = "";
                HashMap hashMap = new HashMap();
                m19488b = c12270g.m19488b();
                m19488b.beginTransaction();
                try {
                    C11314a c11314a = (C11314a) C12270g.m19487q(m19488b.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new C0044M(c12270g, hashMap, c0064d0, 12));
                    m19488b.setTransactionSuccessful();
                    return c11314a;
                } finally {
                }
            case 8:
                C12270g c12270g2 = (C12270g) ((InterfaceC12267d) obj);
                long m5259D = c12270g2.f51842n.m5259D() - c12270g2.f51844p.f51833d;
                m19488b = c12270g2.m19488b();
                m19488b.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(m5259D)};
                    Cursor rawQuery = m19488b.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            c12270g2.m19490i(rawQuery.getInt(0), EnumC11316c.f48041o, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = m19488b.delete("events", "timestamp_ms < ?", strArr);
                    m19488b.setTransactionSuccessful();
                    m19488b.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
            case 9:
                C12270g c12270g3 = (C12270g) ((C11897g) obj).f50296i;
                m19488b = c12270g3.m19488b();
                m19488b.beginTransaction();
                try {
                    m19488b.compileStatement("DELETE FROM log_event_dropped").execute();
                    m19488b.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + c12270g3.f51842n.m5259D()).execute();
                    m19488b.setTransactionSuccessful();
                    return null;
                } finally {
                }
            default:
                C11898h c11898h = (C11898h) obj;
                Iterator it = ((Iterable) ((C12270g) c11898h.f50298b).m19489e(new C11049W0(13))).iterator();
                while (it.hasNext()) {
                    c11898h.f50299c.m19069a((C10712i) it.next(), 1, false);
                }
                return null;
        }
    }

    /* renamed from: c */
    public boolean m18170c(C10375b c10375b, int i8, Bundle bundle) {
        InterfaceC10934c interfaceC10934c;
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 25 && (i8 & 1) != 0) {
            try {
                ((InterfaceC11455h) c10375b.f44270n).mo16235k();
                Parcelable parcelable = (Parcelable) ((InterfaceC11455h) c10375b.f44270n).mo16232h();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e3) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e3);
                return false;
            }
        }
        ClipDescription description = ((InterfaceC11455h) c10375b.f44270n).getDescription();
        InterfaceC11455h interfaceC11455h = (InterfaceC11455h) c10375b.f44270n;
        ClipData clipData = new ClipData(description, new ClipData.Item(interfaceC11455h.mo16234j()));
        if (i9 >= 31) {
            interfaceC10934c = new C10375b(clipData, 2);
        } else {
            C10936d c10936d = new C10936d();
            c10936d.f46550n = clipData;
            c10936d.f46551o = 2;
            interfaceC10934c = c10936d;
        }
        interfaceC10934c.mo16639u(interfaceC11455h.mo16236l());
        interfaceC10934c.mo16635m(bundle);
        return AbstractC10914J.m17772f((C10483v) this.f46982n, interfaceC10934c.mo16630b()) == null;
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        Object obj = this.f46982n;
        switch (this.f46981m) {
            case 0:
                C10162B c10162b = C10162B.f43500n;
                if (!c11008b0.m18003k()) {
                    ((InterfaceC11073f1) obj).mo12533a(c11008b0.f46807t, c11114t0);
                    BinderC11082i1.m18225T1(c11008b0, c11114t0, i8, new C11124w1(0));
                }
                return C10162B.f43500n;
            default:
                return c11008b0.f46792e.mo16763G(c11008b0.f46798k, c11008b0.m18012u(c11114t0), (AbstractC4686f0) obj);
        }
    }

    public /* synthetic */ C11053Y0(C12082Q c12082q, ServiceConnectionC12080O serviceConnectionC12080O) {
        this.f46981m = 11;
        this.f46982n = c12082q;
    }
}
