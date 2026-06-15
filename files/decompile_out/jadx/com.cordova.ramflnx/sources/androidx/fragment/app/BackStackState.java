package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /storage/emulated/0/Android/data/com.apktools.app.decompile/files/decompile_temp/jadx/classes.dex */
class BackStackState implements Parcelable {
    public static final Parcelable.Creator CREATOR = new 1();
    final List mFragments;
    final List mTransactions;

    BackStackState(List list, List list2) {
        this.mFragments = list;
        this.mTransactions = list2;
    }

    BackStackState(Parcel in) {
        this.mFragments = in.createStringArrayList();
        this.mTransactions = in.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    List instantiate(FragmentManager fm, Map map) {
        Map hashMap = new HashMap(this.mFragments.size());
        for (String fWho : this.mFragments) {
            Fragment existingFragment = (Fragment) map.get(fWho);
            if (existingFragment != null) {
                hashMap.put(existingFragment.mWho, existingFragment);
            } else {
                FragmentState fragmentState = fm.getFragmentStore().setSavedState(fWho, null);
                if (fragmentState != null) {
                    Fragment fragment = fragmentState.instantiate(fm.getFragmentFactory(), fm.getHost().getContext().getClassLoader());
                    hashMap.put(fragment.mWho, fragment);
                }
            }
        }
        ArrayList<BackStackRecord> transactions = new ArrayList<>();
        for (BackStackRecordState backStackRecordState : this.mTransactions) {
            transactions.add(backStackRecordState.instantiate(fm, hashMap));
        }
        return transactions;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(Parcel dest, int flags) {
        dest.writeStringList(this.mFragments);
        dest.writeTypedList(this.mTransactions);
    }

    class 1 implements Parcelable.Creator {
        1() {
        }

        public BackStackState createFromParcel(Parcel in) {
            return new BackStackState(in);
        }

        public BackStackState[] newArray(int size) {
            return new BackStackState[size];
        }
    }
}
