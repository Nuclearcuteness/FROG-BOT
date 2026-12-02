package p369q1;

import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.chromium.net.C10375b;
import p009B0.C0307x;
import p042E7.C0943p;
import p062H0.C1346B;
import p213Y6.AbstractC5779a;
import p325l1.AbstractC9554b;
import p384s.C10835o;

/* renamed from: q1.c */
/* loaded from: classes.dex */
public abstract class AbstractC10678c {

    /* renamed from: a */
    public static final C10835o f45491a = new C10835o(2);

    /* renamed from: b */
    public static final C1346B f45492b = new C1346B(2);

    /* renamed from: a */
    public static C0943p m17169a(Context context, List list) {
        Trace.beginSection(AbstractC5779a.m9581Y("FontProvider.getFontFamilyResult"));
        try {
            ArrayList arrayList = new ArrayList();
            for (int i8 = 0; i8 < list.size(); i8++) {
                C10679d c10679d = (C10679d) list.get(i8);
                ProviderInfo m17170b = m17170b(context.getPackageManager(), c10679d, context.getResources());
                if (m17170b == null) {
                    return new C0943p(3);
                }
                arrayList.add(m17171c(context, c10679d, m17170b.authority));
            }
            return new C0943p(3, arrayList);
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: b */
    public static ProviderInfo m17170b(PackageManager packageManager, C10679d c10679d, Resources resources) {
        Trace.beginSection(AbstractC5779a.m9581Y("FontProvider.getProvider"));
        try {
            List list = c10679d.f45496d;
            String str = c10679d.f45493a;
            String str2 = c10679d.f45494b;
            if (list == null) {
                list = AbstractC9554b.m15843i(resources, 0);
            }
            C10677b c10677b = new C10677b();
            c10677b.f45488a = str;
            c10677b.f45489b = str2;
            c10677b.f45490c = list;
            C10835o c10835o = f45491a;
            ProviderInfo providerInfo = (ProviderInfo) c10835o.m17402b(c10677b);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (resolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            if (!resolveContentProvider.packageName.equals(str2)) {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            C1346B c1346b = f45492b;
            Collections.sort(arrayList, c1346b);
            for (int i8 = 0; i8 < list.size(); i8++) {
                ArrayList arrayList2 = new ArrayList((Collection) list.get(i8));
                Collections.sort(arrayList2, c1346b);
                if (arrayList.size() == arrayList2.size()) {
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        if (!Arrays.equals((byte[]) arrayList.get(i9), (byte[]) arrayList2.get(i9))) {
                            break;
                        }
                    }
                    c10835o.m17403c(c10677b, resolveContentProvider);
                    return resolveContentProvider;
                }
            }
            Trace.endSection();
            return null;
        } finally {
            Trace.endSection();
        }
    }

    /* renamed from: c */
    public static C10684i[] m17171c(Context context, C10679d c10679d, String str) {
        Trace.beginSection(AbstractC5779a.m9581Y("FontProvider.query"));
        try {
            ArrayList arrayList = new ArrayList();
            Uri build = new Uri.Builder().scheme("content").authority(str).build();
            Uri build2 = new Uri.Builder().scheme("content").authority(str).appendPath("file").build();
            InterfaceC10676a c10375b = Build.VERSION.SDK_INT < 24 ? new C10375b(context, build) : new C0307x(context, build);
            Cursor cursor = null;
            try {
                String[] strArr = {"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                Trace.beginSection(AbstractC5779a.m9581Y("ContentQueryWrapper.query"));
                try {
                    cursor = c10375b.mo732j(build, strArr, new String[]{c10679d.f45495c});
                    Trace.endSection();
                    if (cursor != null && cursor.getCount() > 0) {
                        int columnIndex = cursor.getColumnIndex("result_code");
                        ArrayList arrayList2 = new ArrayList();
                        int columnIndex2 = cursor.getColumnIndex("_id");
                        int columnIndex3 = cursor.getColumnIndex("file_id");
                        int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                        int columnIndex5 = cursor.getColumnIndex("font_weight");
                        int columnIndex6 = cursor.getColumnIndex("font_italic");
                        while (cursor.moveToNext()) {
                            int i8 = columnIndex != -1 ? cursor.getInt(columnIndex) : 0;
                            arrayList2.add(new C10684i(columnIndex3 == -1 ? ContentUris.withAppendedId(build, cursor.getLong(columnIndex2)) : ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3)), columnIndex4 != -1 ? cursor.getInt(columnIndex4) : 0, columnIndex5 != -1 ? cursor.getInt(columnIndex5) : 400, columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1, i8));
                        }
                        arrayList = arrayList2;
                    }
                    if (cursor != null) {
                        cursor.close();
                    }
                    c10375b.close();
                    return (C10684i[]) arrayList.toArray(new C10684i[0]);
                } finally {
                }
            } catch (Throwable th) {
                if (cursor != null) {
                    cursor.close();
                }
                c10375b.close();
                throw th;
            }
        } finally {
        }
    }
}
