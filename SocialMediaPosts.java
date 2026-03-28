class SocialMediaPosts
{

  String userName;
  String content;
  float views;
  String postDate;
  String platformName;
  long noofLikes;
  long noofshares;

  public SocialMediaPosts(String userName,String content,float views,String postDate,String platformName,long noofLikes,long noofshares){
	  System.out.println("i am the SocialMediaPosts constructor");
  }
  
  public void getSocialMediaPostsDatas()
  {
	  System.out.println("Username:"+userName);
	  System.out.println("Content:"+content);
	  System.out.println("Views:"+views);
	  System.out.println("Post Date:"+postDate);
	  System.out.println("Platform Name:"+platformName);
	  System.out.println("NO Of Likes:"+noofLikes);
	  System.out.println("No Of Shares:"+noofshares);
	  
	  
	  
	  
	  
	  
  }
  

}