package p354o4;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import p050F6.AbstractC1147p;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p380r4.C10786m;
import p412v4.AbstractC11539e;
import p449z7.C12505z;

/* renamed from: o4.a */
/* loaded from: classes.dex */
public final class C10349a {

    /* renamed from: a */
    public final /* synthetic */ int f44198a;

    public /* synthetic */ C10349a(int i8) {
        this.f44198a = i8;
    }

    /* renamed from: a */
    public final Object m16576a(Object obj, C10786m c10786m) {
        String scheme;
        String authority;
        switch (this.f44198a) {
            case 0:
                return ByteBuffer.wrap((byte[]) obj);
            case 1:
                Uri uri = (Uri) obj;
                if (!AbstractC11539e.m18815c(uri) && ((scheme = uri.getScheme()) == null || scheme.equals("file"))) {
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    if (AbstractC7049p.m12371t1(path, '/') && ((String) AbstractC1147p.m2301M0(uri.getPathSegments())) != null) {
                        if (!AbstractC5444k.m9023c(uri.getScheme(), "file")) {
                            return new File(uri.toString());
                        }
                        String path2 = uri.getPath();
                        if (path2 != null) {
                            return new File(path2);
                        }
                    }
                }
                return null;
            case 2:
                return ((C12505z) obj).f52740i;
            case 3:
                Context context = c10786m.f45933a;
                int intValue = ((Number) obj).intValue();
                try {
                    if (context.getResources().getResourceEntryName(intValue) != null) {
                        return Uri.parse("android.resource://" + context.getPackageName() + '/' + intValue);
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            case 4:
                Uri uri2 = (Uri) obj;
                if (!AbstractC5444k.m9023c(uri2.getScheme(), "android.resource") || (authority = uri2.getAuthority()) == null || AbstractC7049p.m12354c1(authority) || uri2.getPathSegments().size() != 2) {
                    return null;
                }
                String authority2 = uri2.getAuthority();
                if (authority2 == null) {
                    authority2 = "";
                }
                Resources resourcesForApplication = c10786m.f45933a.getPackageManager().getResourcesForApplication(authority2);
                List<String> pathSegments = uri2.getPathSegments();
                int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority2);
                if (identifier == 0) {
                    throw new IllegalStateException(("Invalid android.resource URI: " + uri2).toString());
                }
                return Uri.parse("android.resource://" + authority2 + '/' + identifier);
            default:
                return Uri.parse((String) obj);
        }
    }
}
