package use_case.friend_list;
import entity.User;

public interface FriendListInputBoundary {
    void SortByDate(FriendListInputData list);
    void SortAlphabetically(FriendListInputData list);
    void SortByRelevancy(FriendListInputData list);
    void DeleteFriend(FriendListInputData list, User friend);
    void SuggestedPeople(FriendListInputData list);
    void ViewFriendPoints(FriendListInputData list, User friend);
}
