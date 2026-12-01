;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.business.user.commerce.inventory.order.status

(ns OrderStatusEmail (:require-macros [JR]))

(JR/register 'OrderStatusEmail nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :orderHistory nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :user nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_abeClientInformation p_orderHistory]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_orderHistory (volatile! p_orderHistory) l_storeName (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :abeClientInformation @l_abeClientInformation)
        (JR/fset this :orderHistory @l_orderHistory)
        (vreset! l_storeName (JR/invoke @l_orderHistory :jm_getStoreName_0))
        (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))
        (JR/fset this :user (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_getUser_1 (JR/invoke @l_orderHistory :jm_getUserName_0))))
  this)

(defn jnew_2 [p_abeClientInformation p_orderHistory ]
  (let [o (JR/alloc 'OrderStatusEmail)] (jinit_2 o p_abeClientInformation p_orderHistory) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke this :jm_notifyStoreAdmin_0)
        (JR/invoke this :jm_notifyUser_0)))

    
(defn jm_notifyStoreAdmin_0 [this]
  (let [ l_adminEmailSubject (volatile! nil) l_adminEmailTextBody (volatile! nil) l_adminBasicEmailInfo (volatile! nil) l_storeAdminBasicEmailInfo (volatile! nil) l_storeAdminEmailInfo (volatile! nil) l_adminEmailInfo (volatile! nil) l_userEmailEventNameData (volatile! nil) l_adminUserEmailEventHandler (volatile! nil) l_storeAdminUserEmailEventHandler (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Order Email" this "emailStoreAdmin")))
            (vreset! l_adminEmailSubject (str (JR/s (str (JR/s "Order ") (JR/s (JR/invoke (JR/fget this :orderHistory) :jm_getStatus_0)))) (JR/s " Attempt")))
            (vreset! l_adminEmailTextBody (str (JR/s (str (JR/s (str (JR/s "Order attempt: ") (JR/s (JR/invoke (JR/fget this :orderHistory) :jm_getId_0)))) (JR/s " Preprocessing by: "))) (JR/s (JR/invoke (JR/fget this :user) :jm_getUserName_0))))
            (vreset! l_adminBasicEmailInfo (AdminEmailInfo/jnew_2 @l_adminEmailSubject @l_adminEmailTextBody))
            (vreset! l_storeAdminBasicEmailInfo (StoreEmailInfo/jnew_3 (JR/fget this :storeFrontInterface) @l_adminEmailSubject @l_adminEmailTextBody))
            (vreset! l_storeAdminEmailInfo (EmailInfo/jnew_1 @l_storeAdminBasicEmailInfo))
            (vreset! l_adminEmailInfo (EmailInfo/jnew_1 @l_adminBasicEmailInfo))
            (vreset! l_userEmailEventNameData (JR/scall 'UserEmailEventNameData :jm_getInstance_1 (JR/invoke (JR/fget this :orderHistory) :jm_getStatus_0)))
            (vreset! l_adminUserEmailEventHandler (JR/invoke (JR/scall 'AdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) @l_userEmailEventNameData))
            (vreset! l_storeAdminUserEmailEventHandler (JR/invoke (JR/scall 'StoreAdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_3 @l_userEmailEventNameData (JR/fget this :abeClientInformation) (JR/fget this :storeFrontInterface)))
            (JR/invoke @l_storeAdminUserEmailEventHandler :jm_receiveEmailInfo_2 @l_userEmailEventNameData @l_storeAdminEmailInfo)
            (JR/invoke @l_adminUserEmailEventHandler :jm_receiveEmailInfo_2 @l_userEmailEventNameData @l_adminEmailInfo))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "emailAdmin" @l_e)))) :else (throw jt)))))))

    
(defn jm_notifyUser_0 [this]
  (let [ l_subject (volatile! nil) l_textBody (volatile! nil) l_basicEmailInfo (volatile! nil) l_emailInfo (volatile! nil) l_userEmailEventNameData (volatile! nil) l_userEmailEventHandler (volatile! nil) l_e (volatile! nil)]
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGING))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Email User" this "notifyUser()")))
            (vreset! l_subject (str (JR/s (str (JR/s "Order ") (JR/s (JR/invoke (JR/fget this :orderHistory) :jm_getStatus_0)))) (JR/s " Attempt")))
            (vreset! l_textBody (str (JR/s (str (JR/s (str (JR/s "Order attempt: ") (JR/s (JR/invoke (JR/fget this :orderHistory) :jm_getId_0)))) (JR/s " Preprocessing by: "))) (JR/s (JR/invoke (JR/fget this :user) :jm_getUserName_0))))
            (vreset! l_basicEmailInfo (StoreEmailInfo/jnew_3 (JR/fget this :storeFrontInterface) @l_subject @l_textBody))
            (vreset! l_emailInfo (EmailInfo/jnew_1 @l_basicEmailInfo))
            (vreset! l_userEmailEventNameData (JR/scall 'UserEmailEventNameData :jm_getInstance_1 (JR/invoke (JR/fget this :orderHistory) :jm_getStatus_0)))
            (vreset! l_userEmailEventHandler (JR/invoke (JR/scall 'UserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) @l_userEmailEventNameData (JR/fget this :user)))
            (JR/invoke @l_userEmailEventHandler :jm_receiveEmailInfo_2 @l_userEmailEventNameData @l_emailInfo))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "notifyUser" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt)))))))



