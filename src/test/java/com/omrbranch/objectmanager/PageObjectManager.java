package com.omrbranch.objectmanager;

import com.omrbranch.pages.BookHotelPage;
import com.omrbranch.pages.BookingConfirmPage;
import com.omrbranch.pages.CancelBookingPage;
import com.omrbranch.pages.ChangeBookingPage;
import com.omrbranch.pages.ExploreHotelPage;
import com.omrbranch.pages.LoginPage;
import com.omrbranch.pages.SelectHotelPage;

public class PageObjectManager {
private LoginPage loginPage;
private ExploreHotelPage exploreHotelPage;

private SelectHotelPage selectHotelPage;
private BookHotelPage bookHotelPage;
private BookingConfirmPage bookingConfirmPage;
private ChangeBookingPage changeBookingPage;
private CancelBookingPage cancelBookingPage;
public LoginPage getLoginPage() {
	return (loginPage==null)?loginPage=new LoginPage():loginPage;
}
public SelectHotelPage getSelectHotelPage() {
	return (selectHotelPage==null)?selectHotelPage=new SelectHotelPage():selectHotelPage;

}
public ExploreHotelPage getExploreHotelPage() {
	return (exploreHotelPage==null)?exploreHotelPage=new ExploreHotelPage():exploreHotelPage;

}
public BookHotelPage getBookHotelPage() {
	return (bookHotelPage==null)?bookHotelPage=new BookHotelPage():bookHotelPage;

}
public BookingConfirmPage getBookingConfirmPage() {
	return (bookingConfirmPage==null)?bookingConfirmPage=new BookingConfirmPage():bookingConfirmPage;

}
public ChangeBookingPage getChangingBookingPage() {
	return (changeBookingPage==null)?changeBookingPage=new ChangeBookingPage():changeBookingPage;

}

public CancelBookingPage getCancelBookingPage() {
	return (cancelBookingPage==null)?cancelBookingPage=new CancelBookingPage():cancelBookingPage;

}



}
