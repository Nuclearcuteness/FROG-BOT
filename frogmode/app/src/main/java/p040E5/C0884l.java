package p040E5;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.session.C6062z;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p083J5.AbstractC1929a;
import p085J7.AbstractC1957d;
import p092K5.AbstractC2713a;
import p142Q5.AbstractC3703a;
import p188W.AbstractC5147m;

/* renamed from: E5.l */
/* loaded from: classes3.dex */
public final class C0884l extends AbstractC3703a {

    /* renamed from: q */
    public static final C6062z f3167q;

    /* renamed from: m */
    public final ArrayList f3168m;

    /* renamed from: n */
    public final Bundle f3169n;

    /* renamed from: o */
    public int f3170o;

    /* renamed from: p */
    public static final String[] f3166p = {"none", "String", "int", "double", "ISO-8601 date String", "Time in milliseconds as long"};
    public static final Parcelable.Creator<C0884l> CREATOR = new C0895w(11);

    static {
        C6062z c6062z = new C6062z(7);
        c6062z.m10099h0("com.google.android.gms.cast.metadata.CREATION_DATE", 4, "creationDateTime");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.RELEASE_DATE", 4, "releaseDate");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.BROADCAST_DATE", 4, "originalAirdate");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.TITLE", 1, "title");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.SUBTITLE", 1, "subtitle");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.ARTIST", 1, "artist");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.ALBUM_ARTIST", 1, "albumArtist");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.ALBUM_TITLE", 1, "albumName");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.COMPOSER", 1, "composer");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.DISC_NUMBER", 2, "discNumber");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.TRACK_NUMBER", 2, "trackNumber");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.SEASON_NUMBER", 2, "season");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.EPISODE_NUMBER", 2, "episode");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.SERIES_TITLE", 1, "seriesTitle");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.STUDIO", 1, "studio");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.WIDTH", 2, "width");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.HEIGHT", 2, "height");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.LOCATION_NAME", 1, "location");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.LOCATION_LATITUDE", 3, "latitude");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", 3, "longitude");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.SECTION_DURATION", 5, "sectionDuration");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", 5, "sectionStartTimeInMedia");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", 5, "sectionStartAbsoluteTime");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", 5, "sectionStartTimeInContainer");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.QUEUE_ITEM_ID", 2, "queueItemId");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.BOOK_TITLE", 1, "bookTitle");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.CHAPTER_NUMBER", 2, "chapterNumber");
        c6062z.m10099h0("com.google.android.gms.cast.metadata.CHAPTER_TITLE", 1, "chapterTitle");
        f3167q = c6062z;
    }

    public C0884l(ArrayList arrayList, Bundle bundle, int i8) {
        this.f3168m = arrayList;
        this.f3169n = bundle;
        this.f3170o = i8;
    }

    /* renamed from: d */
    public static void m1964d(int i8, String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("null and empty keys are not allowed");
        }
        Integer num = (Integer) ((HashMap) f3167q.f24123p).get(str);
        int intValue = num != null ? num.intValue() : 0;
        if (intValue != i8 && intValue != 0) {
            throw new IllegalArgumentException(AbstractC5147m.m8444o("Value for ", str, " must be a ", f3166p[i8]));
        }
    }

    /* renamed from: g */
    public static boolean m1965g(Bundle bundle, Bundle bundle2) {
        if (bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if ((obj instanceof Bundle) && (obj2 instanceof Bundle) && !m1965g((Bundle) obj, (Bundle) obj2)) {
                return false;
            }
            if (obj == null) {
                if (obj2 != null || !bundle2.containsKey(str)) {
                    return false;
                }
            } else if (!obj.equals(obj2)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    public final String m1966b(String str) {
        m1964d(1, str);
        return this.f3169n.getString(str);
    }

    /* renamed from: c */
    public final void m1967c(String str, String str2) {
        m1964d(1, str);
        this.f3169n.putString(str, str2);
    }

    /* renamed from: e */
    public final JSONObject m1968e() {
        Bundle bundle;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("metadataType", this.f3170o);
        } catch (JSONException unused) {
        }
        JSONArray m4912b = AbstractC2713a.m4912b(this.f3168m);
        if (m4912b.length() != 0) {
            try {
                jSONObject.put("images", m4912b);
            } catch (JSONException unused2) {
            }
        }
        ArrayList arrayList = new ArrayList();
        int i8 = this.f3170o;
        if (i8 == 0) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i8 == 1) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i8 == 2) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i8 == 3) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i8 == 4) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        } else if (i8 == 5) {
            Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.BOOK_TITLE", "com.google.android.gms.cast.metadata.SUBTITLE");
        }
        Collections.addAll(arrayList, "com.google.android.gms.cast.metadata.SECTION_DURATION", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID");
        try {
            int size = arrayList.size();
            int i9 = 0;
            while (true) {
                bundle = this.f3169n;
                if (i9 >= size) {
                    break;
                }
                Object obj = arrayList.get(i9);
                i9++;
                String str = (String) obj;
                if (str != null && bundle.containsKey(str)) {
                    C6062z c6062z = f3167q;
                    String str2 = (String) ((HashMap) c6062z.f24121n).get(str);
                    if (str2 != null) {
                        Integer num = (Integer) ((HashMap) c6062z.f24123p).get(str);
                        int intValue = num != null ? num.intValue() : 0;
                        if (intValue != 1) {
                            if (intValue == 2) {
                                jSONObject.put(str2, bundle.getInt(str));
                            } else if (intValue == 3) {
                                jSONObject.put(str2, bundle.getDouble(str));
                            } else if (intValue != 4) {
                                if (intValue == 5) {
                                    long j8 = bundle.getLong(str);
                                    Pattern pattern = AbstractC1929a.f6965a;
                                    jSONObject.put(str2, j8 / 1000.0d);
                                }
                            }
                        }
                        jSONObject.put(str2, bundle.getString(str));
                    }
                }
            }
            for (String str3 : bundle.keySet()) {
                if (!str3.startsWith("com.google.")) {
                    Object obj2 = bundle.get(str3);
                    if (obj2 instanceof String) {
                        jSONObject.put(str3, obj2);
                    } else if (obj2 instanceof Integer) {
                        jSONObject.put(str3, obj2);
                    } else if (obj2 instanceof Double) {
                        jSONObject.put(str3, obj2);
                    }
                }
            }
        } catch (JSONException unused3) {
        }
        return jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0884l)) {
            return false;
        }
        C0884l c0884l = (C0884l) obj;
        return m1965g(this.f3169n, c0884l.f3169n) && this.f3168m.equals(c0884l.f3168m);
    }

    /* renamed from: f */
    public final void m1969f(JSONObject jSONObject) {
        HashSet hashSet;
        Bundle bundle = this.f3169n;
        bundle.clear();
        ArrayList arrayList = this.f3168m;
        arrayList.clear();
        this.f3170o = 0;
        try {
            this.f3170o = jSONObject.getInt("metadataType");
        } catch (JSONException unused) {
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("images");
        if (optJSONArray != null) {
            AbstractC2713a.m4913c(arrayList, optJSONArray);
        }
        ArrayList arrayList2 = new ArrayList();
        int i8 = this.f3170o;
        if (i8 == 0) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i8 == 1) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.STUDIO", "com.google.android.gms.cast.metadata.SUBTITLE", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i8 == 2) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.SERIES_TITLE", "com.google.android.gms.cast.metadata.SEASON_NUMBER", "com.google.android.gms.cast.metadata.EPISODE_NUMBER", "com.google.android.gms.cast.metadata.BROADCAST_DATE");
        } else if (i8 == 3) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ALBUM_TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.ALBUM_ARTIST", "com.google.android.gms.cast.metadata.COMPOSER", "com.google.android.gms.cast.metadata.TRACK_NUMBER", "com.google.android.gms.cast.metadata.DISC_NUMBER", "com.google.android.gms.cast.metadata.RELEASE_DATE");
        } else if (i8 == 4) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.ARTIST", "com.google.android.gms.cast.metadata.LOCATION_NAME", "com.google.android.gms.cast.metadata.LOCATION_LATITUDE", "com.google.android.gms.cast.metadata.LOCATION_LONGITUDE", "com.google.android.gms.cast.metadata.WIDTH", "com.google.android.gms.cast.metadata.HEIGHT", "com.google.android.gms.cast.metadata.CREATION_DATE");
        } else if (i8 == 5) {
            Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.CHAPTER_TITLE", "com.google.android.gms.cast.metadata.CHAPTER_NUMBER", "com.google.android.gms.cast.metadata.TITLE", "com.google.android.gms.cast.metadata.BOOK_TITLE", "com.google.android.gms.cast.metadata.SUBTITLE");
        }
        Collections.addAll(arrayList2, "com.google.android.gms.cast.metadata.SECTION_DURATION", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_MEDIA", "com.google.android.gms.cast.metadata.SECTION_START_ABSOLUTE_TIME", "com.google.android.gms.cast.metadata.SECTION_START_TIME_IN_CONTAINER", "com.google.android.gms.cast.metadata.QUEUE_ITEM_ID");
        HashSet hashSet2 = new HashSet(arrayList2);
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next != null && !"metadataType".equals(next)) {
                    C6062z c6062z = f3167q;
                    String str = (String) ((HashMap) c6062z.f24122o).get(next);
                    if (str == null) {
                        hashSet = hashSet2;
                        Object obj = jSONObject.get(next);
                        if (obj instanceof String) {
                            bundle.putString(next, (String) obj);
                        } else if (obj instanceof Integer) {
                            bundle.putInt(next, ((Integer) obj).intValue());
                        } else if (obj instanceof Double) {
                            bundle.putDouble(next, ((Double) obj).doubleValue());
                        }
                    } else if (hashSet2.contains(str)) {
                        try {
                            Object obj2 = jSONObject.get(next);
                            if (obj2 != null) {
                                Integer num = (Integer) ((HashMap) c6062z.f24123p).get(str);
                                int intValue = num != null ? num.intValue() : 0;
                                if (intValue == 1) {
                                    hashSet = hashSet2;
                                    if (obj2 instanceof String) {
                                        bundle.putString(str, (String) obj2);
                                    }
                                } else if (intValue == 2) {
                                    hashSet = hashSet2;
                                    if (obj2 instanceof Integer) {
                                        bundle.putInt(str, ((Integer) obj2).intValue());
                                    }
                                } else if (intValue == 3) {
                                    hashSet = hashSet2;
                                    double optDouble = jSONObject.optDouble(next);
                                    if (!Double.isNaN(optDouble)) {
                                        bundle.putDouble(str, optDouble);
                                    }
                                } else if (intValue == 4) {
                                    hashSet = hashSet2;
                                    if (obj2 instanceof String) {
                                        String str2 = (String) obj2;
                                        if (AbstractC2713a.m4911a(str2) != null) {
                                            bundle.putString(str, str2);
                                        }
                                    }
                                } else if (intValue == 5) {
                                    long optLong = jSONObject.optLong(next);
                                    Pattern pattern = AbstractC1929a.f6965a;
                                    hashSet = hashSet2;
                                    try {
                                        bundle.putLong(str, optLong * 1000);
                                    } catch (JSONException unused2) {
                                    }
                                }
                            }
                        } catch (JSONException unused3) {
                            hashSet = hashSet2;
                        }
                    }
                    hashSet2 = hashSet;
                }
            }
        } catch (JSONException unused4) {
        }
    }

    public final int hashCode() {
        int i8 = 17;
        Bundle bundle = this.f3169n;
        if (bundle != null) {
            Iterator<String> it = bundle.keySet().iterator();
            while (it.hasNext()) {
                Object obj = bundle.get(it.next());
                i8 = (i8 * 31) + (obj != null ? obj.hashCode() : 0);
            }
        }
        return this.f3168m.hashCode() + (i8 * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4061V(parcel, 2, this.f3168m);
        AbstractC1957d.m4052M(parcel, 3, this.f3169n);
        int i9 = this.f3170o;
        AbstractC1957d.m4065Z(parcel, 4, 4);
        parcel.writeInt(i9);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }

    public C0884l(int i8) {
        this(new ArrayList(), new Bundle(), i8);
    }
}
