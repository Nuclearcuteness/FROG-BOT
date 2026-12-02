package p297i2;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import p172U1.C4681d;
import p189W0.C5179E;
import p270f2.C7103O;

/* renamed from: i2.d */
/* loaded from: classes3.dex */
public final class C7754d extends ContentObserver {

    /* renamed from: a */
    public final ContentResolver f31707a;

    /* renamed from: b */
    public final Uri f31708b;

    /* renamed from: c */
    public final /* synthetic */ C7103O f31709c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7754d(C7103O c7103o, Handler handler, ContentResolver contentResolver, Uri uri) {
        super(handler);
        this.f31709c = c7103o;
        this.f31707a = contentResolver;
        this.f31708b = uri;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z8) {
        C7103O c7103o = this.f31709c;
        c7103o.m12439a(C7752b.m13376b(c7103o.f28566a, (C4681d) c7103o.f28575j, (C5179E) c7103o.f28574i));
    }
}
