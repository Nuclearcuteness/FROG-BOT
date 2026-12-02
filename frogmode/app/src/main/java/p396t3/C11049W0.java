package p396t3;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.UrlRequest;
import p011B2.C0324h;
import p014B5.AbstractC0362a;
import p199X1.InterfaceC5627j;
import p292h6.InterfaceC7618d;
import p301i6.AbstractC8318Q;
import p335m2.C10127h;
import p373q5.C10712i;
import p438y5.InterfaceC12268e;

/* renamed from: t3.W0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11049W0 implements InterfaceC11076g1, InterfaceC5627j, InterfaceC11079h1, InterfaceC7618d, InterfaceC12268e {

    /* renamed from: m */
    public final /* synthetic */ int f46976m;

    public /* synthetic */ C11049W0(int i8) {
        this.f46976m = i8;
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        C11100o1 c11100o1 = (C11100o1) obj;
        switch (this.f46976m) {
            case 1:
                c11100o1.mo5705d0();
                break;
            case 2:
            case 3:
            case 5:
            default:
                c11100o1.mo5655E();
                break;
            case 4:
                c11100o1.stop();
                break;
            case 6:
                c11100o1.mo5702c();
                break;
            case 7:
                c11100o1.mo5691W();
                break;
        }
    }

    @Override // p292h6.InterfaceC7618d
    public Object apply(Object obj) {
        switch (this.f46976m) {
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return AbstractC8318Q.m13924t(Integer.valueOf(((C0324h) obj).f1059m));
            default:
                Cursor rawQuery = ((SQLiteDatabase) obj).rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (rawQuery.moveToNext()) {
                        C10127h m17192a = C10712i.m17192a();
                        m17192a.m16226G(rawQuery.getString(1));
                        m17192a.f43376p = AbstractC0362a.m866b(rawQuery.getInt(2));
                        String string = rawQuery.getString(3);
                        m17192a.f43375o = string == null ? null : Base64.decode(string, 0);
                        arrayList.add(m17192a.m16238p());
                    }
                    return arrayList;
                } finally {
                    rawQuery.close();
                }
        }
    }

    @Override // p396t3.InterfaceC11076g1
    /* renamed from: b */
    public void mo18040b(C11100o1 c11100o1, C11114t0 c11114t0, List list) {
        switch (this.f46976m) {
            case 0:
                c11100o1.mo5727o0(list);
                break;
            default:
                c11100o1.mo5727o0(list);
                break;
        }
    }

    @Override // p396t3.InterfaceC11079h1
    /* renamed from: f */
    public Object mo319f(C11008B0 c11008b0, C11114t0 c11114t0, int i8) {
        switch (this.f46976m) {
            case 3:
                c11008b0.getClass();
                throw new ClassCastException();
            case 5:
                c11008b0.getClass();
                throw new ClassCastException();
            case 8:
                c11008b0.getClass();
                throw new ClassCastException();
            default:
                c11008b0.getClass();
                throw new ClassCastException();
        }
    }
}
