package p346n4;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import p195W6.AbstractC5444k;
import p380r4.C10786m;
import p412v4.AbstractC11539e;

/* renamed from: n4.c */
/* loaded from: classes.dex */
public final class C10294c implements InterfaceC10293b {
    @Override // p346n4.InterfaceC10293b
    /* renamed from: a */
    public final String mo16420a(Object obj, C10786m c10786m) {
        Uri uri = (Uri) obj;
        if (!AbstractC5444k.m9023c(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append('-');
        Configuration configuration = c10786m.f45933a.getResources().getConfiguration();
        Bitmap.Config[] configArr = AbstractC11539e.f49124a;
        sb.append(configuration.uiMode & 48);
        return sb.toString();
    }
}
