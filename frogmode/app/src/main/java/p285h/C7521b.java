package p285h;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p129P.AbstractC3487a;
import p189W0.C5179E;
import p195W6.AbstractC5444k;
import p276g.C7340k;

/* renamed from: h.b */
/* loaded from: classes3.dex */
public final class C7521b extends AbstractC3487a {

    /* renamed from: e */
    public final /* synthetic */ int f30993e;

    public /* synthetic */ C7521b(int i8) {
        this.f30993e = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r0 >= 2) goto L11;
     */
    @Override // p129P.AbstractC3487a
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent mo3605K(Context context, Object obj) {
        Intent intent;
        int extensionVersion;
        switch (this.f30993e) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "input");
                Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str);
                AbstractC5444k.m9027g(type, "Intent(Intent.ACTION_GET…          .setType(input)");
                return type;
            case 1:
                String[] strArr = (String[]) obj;
                AbstractC5444k.m9028h(strArr, "input");
                Intent type2 = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
                AbstractC5444k.m9027g(type2, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
                return type2;
            case 2:
                Uri uri = (Uri) obj;
                Intent intent2 = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
                if (Build.VERSION.SDK_INT >= 26 && uri != null) {
                    intent2.putExtra("android.provider.extra.INITIAL_URI", uri);
                }
                return intent2;
            case 3:
                String[] strArr2 = (String[]) obj;
                AbstractC5444k.m9028h(strArr2, "input");
                Intent type3 = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr2).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
                AbstractC5444k.m9027g(type3, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
                return type3;
            default:
                C7340k c7340k = (C7340k) obj;
                AbstractC5444k.m9028h(c7340k, "input");
                int i8 = Build.VERSION.SDK_INT;
                if (i8 < 33) {
                    if (i8 >= 30) {
                        extensionVersion = SdkExtensions.getExtensionVersion(30);
                        break;
                    }
                    if (context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) != null) {
                        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
                        if (resolveActivity == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ActivityInfo activityInfo = resolveActivity.activityInfo;
                        intent = new Intent("androidx.activity.result.contract.action.PICK_IMAGES");
                        intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                        intent.setType(AbstractC6689e.m11946O(c7340k.f30124a));
                    } else {
                        if (context.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112) == null) {
                            Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                            intent3.setType(AbstractC6689e.m11946O(c7340k.f30124a));
                            if (intent3.getType() != null) {
                                return intent3;
                            }
                            intent3.setType("*/*");
                            intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                            return intent3;
                        }
                        ResolveInfo resolveActivity2 = context.getPackageManager().resolveActivity(new Intent("com.google.android.gms.provider.action.PICK_IMAGES"), 1114112);
                        if (resolveActivity2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ActivityInfo activityInfo2 = resolveActivity2.activityInfo;
                        intent = new Intent("com.google.android.gms.provider.action.PICK_IMAGES");
                        intent.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                        intent.setType(AbstractC6689e.m11946O(c7340k.f30124a));
                    }
                    return intent;
                }
                Intent intent4 = new Intent("android.provider.action.PICK_IMAGES");
                intent4.setType(AbstractC6689e.m11946O(c7340k.f30124a));
                return intent4;
        }
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: S */
    public final C5179E mo3606S(Context context, Object obj) {
        switch (this.f30993e) {
            case 0:
                AbstractC5444k.m9028h((String) obj, "input");
                break;
            case 1:
                AbstractC5444k.m9028h((String[]) obj, "input");
                break;
            case 2:
                break;
            case 3:
                AbstractC5444k.m9028h((String[]) obj, "input");
                break;
            default:
                AbstractC5444k.m9028h((C7340k) obj, "input");
                break;
        }
        return null;
    }

    @Override // p129P.AbstractC3487a
    /* renamed from: W */
    public final Object mo3607W(Intent intent, int i8) {
        List arrayList;
        switch (this.f30993e) {
            case 0:
                if (i8 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 1:
                if (i8 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 2:
                if (i8 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    return intent.getData();
                }
                return null;
            case 3:
                if (i8 != -1) {
                    intent = null;
                }
                C1157z c1157z = C1157z.f3959m;
                if (intent == null) {
                    return c1157z;
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data = intent.getData();
                if (data != null) {
                    linkedHashSet.add(data);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    return c1157z;
                }
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i9 = 0; i9 < itemCount; i9++) {
                        Uri uri = clipData.getItemAt(i9).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            default:
                if (i8 != -1) {
                    intent = null;
                }
                if (intent == null) {
                    return null;
                }
                Uri data2 = intent.getData();
                if (data2 != null) {
                    return data2;
                }
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Uri data3 = intent.getData();
                if (data3 != null) {
                    linkedHashSet2.add(data3);
                }
                ClipData clipData2 = intent.getClipData();
                if (clipData2 == null && linkedHashSet2.isEmpty()) {
                    arrayList = C1157z.f3959m;
                } else {
                    if (clipData2 != null) {
                        int itemCount2 = clipData2.getItemCount();
                        for (int i10 = 0; i10 < itemCount2; i10++) {
                            Uri uri2 = clipData2.getItemAt(i10).getUri();
                            if (uri2 != null) {
                                linkedHashSet2.add(uri2);
                            }
                        }
                    }
                    arrayList = new ArrayList(linkedHashSet2);
                }
                return (Uri) AbstractC1147p.m2301M0(arrayList);
        }
    }

    public /* synthetic */ C7521b(boolean z8) {
        this.f30993e = 1;
    }
}
