package p411v3;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.media.MediaCodecInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import p003A2.C0044M;
import p134P5.C3540c;
import p172U1.C4689h;
import p199X1.InterfaceC5634q;
import p373q5.C10712i;
import p405u5.EnumC11316c;
import p429x5.C11897g;
import p438y5.C12265b;
import p438y5.C12269f;
import p438y5.C12270g;
import p438y5.InterfaceC12268e;
import p447z5.InterfaceC12464b;

/* renamed from: v3.s */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11526s implements InterfaceC11529u, InterfaceC5634q, InterfaceC12464b, InterfaceC12268e {

    /* renamed from: m */
    public final /* synthetic */ int f49088m;

    /* renamed from: n */
    public final /* synthetic */ Object f49089n;

    /* renamed from: o */
    public final /* synthetic */ Object f49090o;

    public /* synthetic */ C11526s(Object obj, int i8, Object obj2) {
        this.f49088m = i8;
        this.f49089n = obj;
        this.f49090o = obj2;
    }

    @Override // p411v3.InterfaceC11529u
    /* renamed from: a */
    public int mo3878a(MediaCodecInfo mediaCodecInfo) {
        C4689h c4689h = (C4689h) this.f49090o;
        c4689h.getClass();
        return AbstractC11473I.m18719h(mediaCodecInfo, (String) this.f49089n, c4689h) ? 0 : Integer.MAX_VALUE;
    }

    @Override // p438y5.InterfaceC12268e
    public Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        C12270g c12270g = (C12270g) this.f49089n;
        c12270g.getClass();
        ArrayList arrayList = new ArrayList();
        C10712i c10712i = (C10712i) this.f49090o;
        Long m19485c = C12270g.m19485c(sQLiteDatabase, c10712i);
        if (m19485c != null) {
            C12270g.m19487q(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{m19485c.toString()}, null, null, null, String.valueOf(c12270g.f51844p.f51831b)), new C0044M(c12270g, arrayList, c10712i, 11));
        }
        HashMap hashMap = new HashMap();
        StringBuilder sb = new StringBuilder("event_id IN (");
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            sb.append(((C12265b) arrayList.get(i8)).f51835a);
            if (i8 < arrayList.size() - 1) {
                sb.append(',');
            }
        }
        sb.append(')');
        Cursor query = sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb.toString(), null, null, null, null);
        while (query.moveToNext()) {
            try {
                long j8 = query.getLong(0);
                Set set = (Set) hashMap.get(Long.valueOf(j8));
                if (set == null) {
                    set = new HashSet();
                    hashMap.put(Long.valueOf(j8), set);
                }
                set.add(new C12269f(query.getString(1), query.getString(2)));
            } catch (Throwable th) {
                query.close();
                throw th;
            }
        }
        query.close();
        ListIterator listIterator = arrayList.listIterator();
        while (listIterator.hasNext()) {
            C12265b c12265b = (C12265b) listIterator.next();
            if (hashMap.containsKey(Long.valueOf(c12265b.f51835a))) {
                C3540c m17191c = c12265b.f51837c.m17191c();
                long j9 = c12265b.f51835a;
                for (C12269f c12269f : (Set) hashMap.get(Long.valueOf(j9))) {
                    m17191c.m6522a(c12269f.f51838a, c12269f.f51839b);
                }
                listIterator.set(new C12265b(j9, c12265b.f51836b, m17191c.m6524d()));
            }
        }
        return arrayList;
    }

    @Override // p447z5.InterfaceC12464b
    /* renamed from: b */
    public Object mo89b() {
        switch (this.f49088m) {
            case 3:
                C12270g c12270g = (C12270g) ((C11897g) this.f49089n).f50290c;
                c12270g.getClass();
                Iterable iterable = (Iterable) this.f49090o;
                if (iterable.iterator().hasNext()) {
                    c12270g.m19488b().compileStatement("DELETE FROM events WHERE _id in " + C12270g.m19486m(iterable)).execute();
                    break;
                }
                break;
            default:
                C11897g c11897g = (C11897g) this.f49089n;
                c11897g.getClass();
                Iterator it = ((HashMap) this.f49090o).entrySet().iterator();
                while (it.hasNext()) {
                    ((C12270g) c11897g.f50296i).m19490i(((Integer) r2.getValue()).intValue(), EnumC11316c.f48045s, (String) ((Map.Entry) it.next()).getKey());
                }
                break;
        }
        return null;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        InterfaceC11505h0 interfaceC11505h0 = (InterfaceC11505h0) obj;
        switch (this.f49088m) {
            case 1:
                C3540c c3540c = (C3540c) this.f49089n;
                interfaceC11505h0.mo5930b((C11512l) c3540c.f12843m, (C11501f0) c3540c.f12846p, (C11501f0) this.f49090o);
                break;
            default:
                C11512l c11512l = ((C11507i0) this.f49089n).f48942v;
                c11512l.getClass();
                interfaceC11505h0.mo5929a(c11512l, (C11480P) this.f49090o);
                break;
        }
    }
}
