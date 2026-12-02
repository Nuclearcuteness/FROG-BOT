package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import p023C5.C0463a;
import p085J7.AbstractC1957d;
import p134P5.AbstractC3556s;
import p142Q5.AbstractC3703a;

@Deprecated
/* loaded from: classes3.dex */
public class GoogleSignInAccount extends AbstractC3703a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C0463a(0);

    /* renamed from: m */
    public final int f26606m;

    /* renamed from: n */
    public final String f26607n;

    /* renamed from: o */
    public final String f26608o;

    /* renamed from: p */
    public final String f26609p;

    /* renamed from: q */
    public final String f26610q;

    /* renamed from: r */
    public final Uri f26611r;

    /* renamed from: s */
    public String f26612s;

    /* renamed from: t */
    public final long f26613t;

    /* renamed from: u */
    public final String f26614u;

    /* renamed from: v */
    public final ArrayList f26615v;

    /* renamed from: w */
    public final String f26616w;

    /* renamed from: x */
    public final String f26617x;

    /* renamed from: y */
    public final HashSet f26618y = new HashSet();

    public GoogleSignInAccount(int i8, String str, String str2, String str3, String str4, Uri uri, String str5, long j8, String str6, ArrayList arrayList, String str7, String str8) {
        this.f26606m = i8;
        this.f26607n = str;
        this.f26608o = str2;
        this.f26609p = str3;
        this.f26610q = str4;
        this.f26611r = uri;
        this.f26612s = str5;
        this.f26613t = j8;
        this.f26614u = str6;
        this.f26615v = arrayList;
        this.f26616w = str7;
        this.f26617x = str8;
    }

    /* renamed from: b */
    public static GoogleSignInAccount m11600b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl");
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i8 = 0; i8 < length; i8++) {
            hashSet.add(new Scope(1, jSONArray.getString(i8)));
        }
        String optString2 = jSONObject.optString("id");
        String optString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String optString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String optString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String optString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String optString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        String string = jSONObject.getString("obfuscatedIdentifier");
        AbstractC3556s.m6542c(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, optString2, optString3, optString4, optString5, parse, null, parseLong, string, new ArrayList(hashSet), optString6, optString7);
        googleSignInAccount.f26612s = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        if (!googleSignInAccount.f26614u.equals(this.f26614u)) {
            return false;
        }
        HashSet hashSet = new HashSet(googleSignInAccount.f26615v);
        hashSet.addAll(googleSignInAccount.f26618y);
        HashSet hashSet2 = new HashSet(this.f26615v);
        hashSet2.addAll(this.f26618y);
        return hashSet.equals(hashSet2);
    }

    public final int hashCode() {
        int hashCode = this.f26614u.hashCode() + 527;
        HashSet hashSet = new HashSet(this.f26615v);
        hashSet.addAll(this.f26618y);
        return (hashCode * 31) + hashSet.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        int m4063X = AbstractC1957d.m4063X(parcel, 20293);
        AbstractC1957d.m4065Z(parcel, 1, 4);
        parcel.writeInt(this.f26606m);
        AbstractC1957d.m4058S(parcel, 2, this.f26607n);
        AbstractC1957d.m4058S(parcel, 3, this.f26608o);
        AbstractC1957d.m4058S(parcel, 4, this.f26609p);
        AbstractC1957d.m4058S(parcel, 5, this.f26610q);
        AbstractC1957d.m4057R(parcel, 6, this.f26611r, i8);
        AbstractC1957d.m4058S(parcel, 7, this.f26612s);
        AbstractC1957d.m4065Z(parcel, 8, 8);
        parcel.writeLong(this.f26613t);
        AbstractC1957d.m4058S(parcel, 9, this.f26614u);
        AbstractC1957d.m4061V(parcel, 10, this.f26615v);
        AbstractC1957d.m4058S(parcel, 11, this.f26616w);
        AbstractC1957d.m4058S(parcel, 12, this.f26617x);
        AbstractC1957d.m4064Y(parcel, m4063X);
    }
}
