package p395t2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.chromium.net.UrlRequest;
import p029D2.C0562c;
import p129P.AbstractC3489c;
import p152R6.C3991c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p247c4.C6491A;
import p310j4.C8937g;

/* renamed from: t2.i */
/* loaded from: classes.dex */
public final class HandlerC10986i extends Handler {

    /* renamed from: a */
    public final HandlerThread f46677a;

    /* renamed from: b */
    public final C10978a f46678b;

    /* renamed from: c */
    public final C6491A f46679c;

    /* renamed from: d */
    public final Handler f46680d;

    /* renamed from: e */
    public final ArrayList f46681e;

    /* renamed from: f */
    public final HashMap f46682f;

    /* renamed from: g */
    public int f46683g;

    /* renamed from: h */
    public boolean f46684h;

    /* renamed from: i */
    public int f46685i;

    /* renamed from: j */
    public int f46686j;

    /* renamed from: k */
    public int f46687k;

    /* renamed from: l */
    public boolean f46688l;

    public HandlerC10986i(HandlerThread handlerThread, C10978a c10978a, C6491A c6491a, Handler handler, int i8, boolean z8) {
        super(handlerThread.getLooper());
        this.f46677a = handlerThread;
        this.f46678b = c10978a;
        this.f46679c = c6491a;
        this.f46680d = handler;
        this.f46685i = i8;
        this.f46686j = 5;
        this.f46684h = z8;
        this.f46681e = new ArrayList();
        this.f46682f = new HashMap();
    }

    /* renamed from: a */
    public static C10979b m17950a(C10979b c10979b, int i8, int i9) {
        return new C10979b(c10979b.f46637a, i8, c10979b.f46639c, System.currentTimeMillis(), c10979b.f46641e, i9, 0, c10979b.f46644h);
    }

    /* renamed from: b */
    public final C10979b m17951b(String str, boolean z8) {
        int m17952c = m17952c(str);
        if (m17952c != -1) {
            return (C10979b) this.f46681e.get(m17952c);
        }
        if (!z8) {
            return null;
        }
        try {
            return this.f46678b.m17911d(str);
        } catch (IOException e3) {
            AbstractC5622e.m9358e("DownloadManager", "Failed to load download: " + str, e3);
            return null;
        }
    }

    /* renamed from: c */
    public final int m17952c(String str) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f46681e;
            if (i8 >= arrayList.size()) {
                return -1;
            }
            if (((C10979b) arrayList.get(i8)).f46637a.f46720m.equals(str)) {
                return i8;
            }
            i8++;
        }
    }

    /* renamed from: d */
    public final void m17953d(C10979b c10979b) {
        int i8 = c10979b.f46638b;
        AbstractC3489c.m6426F((i8 == 3 || i8 == 4) ? false : true);
        int m17952c = m17952c(c10979b.f46637a.f46720m);
        ArrayList arrayList = this.f46681e;
        if (m17952c == -1) {
            arrayList.add(c10979b);
            Collections.sort(arrayList, new C0562c(20));
        } else {
            boolean z8 = c10979b.f46639c != ((C10979b) arrayList.get(m17952c)).f46639c;
            arrayList.set(m17952c, c10979b);
            if (z8) {
                Collections.sort(arrayList, new C0562c(20));
            }
        }
        try {
            this.f46678b.m17912i(c10979b);
        } catch (IOException e3) {
            AbstractC5622e.m9358e("DownloadManager", "Failed to update index.", e3);
        }
        this.f46680d.obtainMessage(3, new C10985h(c10979b, false, new ArrayList(arrayList), null)).sendToTarget();
    }

    /* renamed from: e */
    public final C10979b m17954e(C10979b c10979b, int i8, int i9) {
        AbstractC3489c.m6426F((i8 == 3 || i8 == 4) ? false : true);
        C10979b m17950a = m17950a(c10979b, i8, i9);
        m17953d(m17950a);
        return m17950a;
    }

    /* renamed from: f */
    public final void m17955f(C10979b c10979b, int i8) {
        if (i8 == 0) {
            if (c10979b.f46638b == 1) {
                m17954e(c10979b, 0, 0);
            }
        } else if (i8 != c10979b.f46642f) {
            int i9 = c10979b.f46638b;
            if (i9 == 0 || i9 == 2) {
                i9 = 1;
            }
            long currentTimeMillis = System.currentTimeMillis();
            m17953d(new C10979b(c10979b.f46637a, i9, c10979b.f46639c, currentTimeMillis, c10979b.f46641e, i8, 0, c10979b.f46644h));
        }
    }

    /* renamed from: g */
    public final void m17956g() {
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        int i8 = 0;
        int i9 = 0;
        while (true) {
            ArrayList arrayList = this.f46681e;
            if (i8 >= arrayList.size()) {
                return;
            }
            C10979b c10979b = (C10979b) arrayList.get(i8);
            HashMap hashMap = this.f46682f;
            C10988k c10988k = (C10988k) hashMap.get(c10979b.f46637a.f46720m);
            C6491A c6491a = this.f46679c;
            int i10 = c10979b.f46638b;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        c10988k.getClass();
                        z11 = c10988k.f46692p;
                        AbstractC3489c.m6426F(!z11);
                        if (this.f46684h || this.f46683g != 0 || i9 >= this.f46685i) {
                            m17954e(c10979b, 0, 0);
                            c10988k.m17961e(false);
                        }
                    } else {
                        if (i10 != 5 && i10 != 7) {
                            throw new IllegalStateException();
                        }
                        if (c10988k != null) {
                            z12 = c10988k.f46692p;
                            if (!z12) {
                                c10988k.m17961e(false);
                            }
                        } else if (!this.f46688l) {
                            C10994q c10994q = c10979b.f46637a;
                            C10988k c10988k2 = new C10988k(c10979b.f46637a, c6491a.m11297j(c10994q), c10979b.f46644h, true, this.f46686j, this);
                            hashMap.put(c10994q.f46720m, c10988k2);
                            this.f46688l = true;
                            c10988k2.start();
                        }
                    }
                } else if (c10988k != null) {
                    z10 = c10988k.f46692p;
                    AbstractC3489c.m6426F(!z10);
                    c10988k.m17961e(false);
                }
            } else if (c10988k != null) {
                z8 = c10988k.f46692p;
                AbstractC3489c.m6426F(!z8);
                c10988k.m17961e(false);
            } else if (this.f46684h || this.f46683g != 0 || this.f46687k >= this.f46685i) {
                c10988k = null;
            } else {
                C10979b m17954e = m17954e(c10979b, 2, 0);
                C10994q c10994q2 = m17954e.f46637a;
                C10988k c10988k3 = new C10988k(m17954e.f46637a, c6491a.m11297j(c10994q2), m17954e.f46644h, false, this.f46686j, this);
                hashMap.put(c10994q2.f46720m, c10988k3);
                int i11 = this.f46687k;
                this.f46687k = i11 + 1;
                if (i11 == 0) {
                    sendEmptyMessageDelayed(12, 5000L);
                }
                c10988k3.start();
                c10988k = c10988k3;
            }
            if (c10988k != null) {
                z9 = c10988k.f46692p;
                if (!z9) {
                    i9++;
                }
            }
            i8++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        C8937g c8937g;
        Cursor cursor;
        C10994q c10994q;
        boolean z8;
        boolean z9;
        Exception exc;
        String str;
        C10994q c10994q2;
        C10994q c10994q3;
        int i8 = 7;
        C8937g c8937g2 = null;
        int i9 = 0;
        r10 = 0;
        int i10 = 0;
        int i11 = 0;
        switch (message.what) {
            case 1:
                int i12 = message.arg1;
                C10978a c10978a = this.f46678b;
                ArrayList arrayList = this.f46681e;
                this.f46683g = i12;
                try {
                    try {
                        c10978a.m17914k();
                        c10978a.m17909b();
                        c8937g = new C8937g(c10978a.m17910c(C10978a.m17907g(0, 1, 2, 5, 7), null), 1);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (IOException e3) {
                    e = e3;
                }
                while (true) {
                    try {
                        cursor = (Cursor) c8937g.f37462n;
                    } catch (IOException e8) {
                        e = e8;
                        c8937g2 = c8937g;
                        AbstractC5622e.m9358e("DownloadManager", "Failed to load index.", e);
                        arrayList.clear();
                        AbstractC5617G.m9294g(c8937g2);
                        this.f46680d.obtainMessage(1, new ArrayList(arrayList)).sendToTarget();
                        m17956g();
                        i10 = 1;
                        this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        c8937g2 = c8937g;
                        AbstractC5617G.m9294g(c8937g2);
                        throw th;
                    }
                    if (!cursor.moveToPosition(cursor.getPosition() + 1)) {
                        AbstractC5617G.m9294g(c8937g);
                        this.f46680d.obtainMessage(1, new ArrayList(arrayList)).sendToTarget();
                        m17956g();
                        i10 = 1;
                        this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                        return;
                    }
                    arrayList.add(C10978a.m17905e((Cursor) c8937g.f37462n));
                }
            case 2:
                this.f46684h = message.arg1 != 0;
                m17956g();
                i10 = 1;
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 3:
                this.f46683g = message.arg1;
                m17956g();
                i10 = 1;
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 4:
                String str2 = (String) message.obj;
                int i13 = message.arg1;
                C10978a c10978a2 = this.f46678b;
                if (str2 == null) {
                    while (true) {
                        ArrayList arrayList2 = this.f46681e;
                        if (i11 < arrayList2.size()) {
                            m17955f((C10979b) arrayList2.get(i11), i13);
                            i11++;
                        } else {
                            try {
                                c10978a2.m17909b();
                                try {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("stop_reason", Integer.valueOf(i13));
                                    c10978a2.f46634a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, C10978a.f46632d, null);
                                } catch (SQLException e9) {
                                    throw new C3991c(e9);
                                }
                            } catch (IOException e10) {
                                AbstractC5622e.m9358e("DownloadManager", "Failed to set manual stop reason", e10);
                            }
                        }
                    }
                } else {
                    C10979b m17951b = m17951b(str2, false);
                    if (m17951b != null) {
                        m17955f(m17951b, i13);
                    } else {
                        try {
                            c10978a2.m17916m(i13, str2);
                        } catch (IOException e11) {
                            AbstractC5622e.m9358e("DownloadManager", "Failed to set manual stop reason: ".concat(str2), e11);
                        }
                    }
                }
                m17956g();
                i10 = 1;
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 5:
                this.f46685i = message.arg1;
                m17956g();
                i10 = 1;
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 6:
                this.f46686j = message.arg1;
                i10 = 1;
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 7:
                C10994q c10994q4 = (C10994q) message.obj;
                int i14 = message.arg1;
                C10979b m17951b2 = m17951b(c10994q4.f46720m, true);
                long currentTimeMillis = System.currentTimeMillis();
                if (m17951b2 != null) {
                    int i15 = m17951b2.f46638b;
                    long j8 = (i15 == 5 || m17951b2.m17919c()) ? currentTimeMillis : m17951b2.f46639c;
                    if (i15 != 5 && i15 != 7) {
                        i8 = i14 != 0 ? 1 : 0;
                    }
                    m17953d(new C10979b(m17951b2.f46637a.m17971a(c10994q4), i8, j8, currentTimeMillis, i14));
                } else {
                    m17953d(new C10979b(c10994q4, i14 != 0 ? 1 : 0, currentTimeMillis, currentTimeMillis, i14));
                }
                m17956g();
                i10 = 1;
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 8:
                String str3 = (String) message.obj;
                C10979b m17951b3 = m17951b(str3, true);
                if (m17951b3 == null) {
                    AbstractC5622e.m9357d("DownloadManager", "Failed to remove nonexistent download: " + str3);
                } else {
                    m17954e(m17951b3, 5, 0);
                    m17956g();
                }
                i10 = 1;
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 9:
                C10978a c10978a3 = this.f46678b;
                ArrayList arrayList3 = new ArrayList();
                try {
                    c10978a3.m17909b();
                    Cursor m17910c = c10978a3.m17910c(C10978a.m17907g(3, 4), null);
                    while (m17910c.moveToPosition(m17910c.getPosition() + 1)) {
                        try {
                            arrayList3.add(C10978a.m17905e(m17910c));
                        } finally {
                        }
                    }
                    m17910c.close();
                } catch (IOException unused) {
                    AbstractC5622e.m9357d("DownloadManager", "Failed to load downloads.");
                }
                int i16 = 0;
                while (true) {
                    ArrayList arrayList4 = this.f46681e;
                    if (i16 >= arrayList4.size()) {
                        for (int i17 = 0; i17 < arrayList3.size(); i17++) {
                            arrayList4.add(m17950a((C10979b) arrayList3.get(i17), 5, 0));
                        }
                        Collections.sort(arrayList4, new C0562c(20));
                        try {
                            c10978a3.m17915l();
                        } catch (IOException e12) {
                            AbstractC5622e.m9358e("DownloadManager", "Failed to update index.", e12);
                        }
                        ArrayList arrayList5 = new ArrayList(arrayList4);
                        for (int i18 = 0; i18 < arrayList4.size(); i18++) {
                            this.f46680d.obtainMessage(3, new C10985h((C10979b) arrayList4.get(i18), false, arrayList5, null)).sendToTarget();
                        }
                        m17956g();
                        i10 = 1;
                        this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                        return;
                    }
                    arrayList4.set(i16, m17950a((C10979b) arrayList4.get(i16), 5, 0));
                    i16++;
                }
            case 10:
                C10988k c10988k = (C10988k) message.obj;
                c10994q = c10988k.f46689m;
                String str4 = c10994q.f46720m;
                this.f46682f.remove(str4);
                z8 = c10988k.f46692p;
                if (z8) {
                    this.f46688l = false;
                } else {
                    int i19 = this.f46687k - 1;
                    this.f46687k = i19;
                    if (i19 == 0) {
                        removeMessages(12);
                    }
                }
                z9 = c10988k.f46695s;
                if (z9) {
                    m17956g();
                } else {
                    exc = c10988k.f46696t;
                    if (exc != null) {
                        StringBuilder sb = new StringBuilder("Task failed: ");
                        c10994q2 = c10988k.f46689m;
                        sb.append(c10994q2);
                        sb.append(", ");
                        sb.append(z8);
                        AbstractC5622e.m9358e("DownloadManager", sb.toString(), exc);
                    }
                    C10979b m17951b4 = m17951b(str4, false);
                    m17951b4.getClass();
                    Handler handler = this.f46680d;
                    C10978a c10978a4 = this.f46678b;
                    ArrayList arrayList6 = this.f46681e;
                    int i20 = m17951b4.f46638b;
                    if (i20 == 2) {
                        AbstractC3489c.m6426F(!z8);
                        C10979b c10979b = new C10979b(m17951b4.f46637a, exc == null ? 3 : 4, m17951b4.f46639c, System.currentTimeMillis(), m17951b4.f46641e, m17951b4.f46642f, exc == null ? 0 : 1, m17951b4.f46644h);
                        arrayList6.remove(m17952c(c10979b.f46637a.f46720m));
                        try {
                            c10978a4.m17912i(c10979b);
                        } catch (IOException e13) {
                            AbstractC5622e.m9358e("DownloadManager", "Failed to update index.", e13);
                        }
                        handler.obtainMessage(3, new C10985h(c10979b, false, new ArrayList(arrayList6), exc)).sendToTarget();
                    } else {
                        if (i20 != 5 && i20 != 7) {
                            throw new IllegalStateException();
                        }
                        AbstractC3489c.m6426F(z8);
                        if (i20 == 7) {
                            int i21 = m17951b4.f46642f;
                            m17954e(m17951b4, i21 == 0 ? 0 : 1, i21);
                            m17956g();
                        } else {
                            C10994q c10994q5 = m17951b4.f46637a;
                            arrayList6.remove(m17952c(c10994q5.f46720m));
                            try {
                                str = c10994q5.f46720m;
                                c10978a4.m17909b();
                            } catch (IOException unused2) {
                                AbstractC5622e.m9357d("DownloadManager", "Failed to remove from database");
                            }
                            try {
                                c10978a4.f46634a.getWritableDatabase().delete("ExoPlayerDownloads", "id = ?", new String[]{str});
                                handler.obtainMessage(3, new C10985h(m17951b4, true, new ArrayList(arrayList6), null)).sendToTarget();
                            } catch (SQLiteException e14) {
                                throw new C3991c(e14);
                            }
                        }
                    }
                    m17956g();
                }
                this.f46680d.obtainMessage(2, i10, this.f46682f.size()).sendToTarget();
                return;
            case 11:
                C10988k c10988k2 = (C10988k) message.obj;
                int i22 = message.arg1;
                int i23 = message.arg2;
                String str5 = AbstractC5617G.f22445a;
                long j9 = ((i22 & 4294967295L) << 32) | (4294967295L & i23);
                c10994q3 = c10988k2.f46689m;
                C10979b m17951b5 = m17951b(c10994q3.f46720m, false);
                m17951b5.getClass();
                if (j9 == m17951b5.f46641e || j9 == -1) {
                    return;
                }
                m17953d(new C10979b(m17951b5.f46637a, m17951b5.f46638b, m17951b5.f46639c, System.currentTimeMillis(), j9, m17951b5.f46642f, m17951b5.f46643g, m17951b5.f46644h));
                return;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                while (true) {
                    ArrayList arrayList7 = this.f46681e;
                    if (i9 >= arrayList7.size()) {
                        sendEmptyMessageDelayed(12, 5000L);
                        return;
                    }
                    C10979b c10979b2 = (C10979b) arrayList7.get(i9);
                    if (c10979b2.f46638b == 2) {
                        try {
                            this.f46678b.m17912i(c10979b2);
                        } catch (IOException e15) {
                            AbstractC5622e.m9358e("DownloadManager", "Failed to update index.", e15);
                        }
                    }
                    i9++;
                }
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                Iterator it = this.f46682f.values().iterator();
                while (it.hasNext()) {
                    ((C10988k) it.next()).m17961e(true);
                }
                try {
                    this.f46678b.m17914k();
                } catch (IOException e16) {
                    AbstractC5622e.m9358e("DownloadManager", "Failed to update index.", e16);
                }
                this.f46681e.clear();
                this.f46677a.quit();
                synchronized (this) {
                    notifyAll();
                }
                return;
            default:
                throw new IllegalStateException();
        }
    }
}
