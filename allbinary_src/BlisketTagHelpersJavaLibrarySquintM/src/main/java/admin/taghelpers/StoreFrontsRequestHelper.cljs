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
;; package admin.taghelpers

(ns StoreFrontsRequestHelper (:require-macros [JR]))

(JR/register 'StoreFrontsRequestHelper 'ModifyTable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :pageContext nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :modifyingStoreFrontInterface nil)
  (JR/fdefault this :portion nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap p_hashMap l_pageContext p_pageContext]
    (ModifyTable/jinit_0 this) (jinitfields this)
        (JR/fset this :pageContext l_pageContext)
        (JR/fset this :request (JR/invoke l_pageContext :jm_getRequest_0))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 l_hashMap l_pageContext))
        (JR/fset this :portion (Portion/jnew_1 l_hashMap))
        (StoreFrontsRequestHelper/jm_getFormData_0 this))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'StoreFrontsRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :storeName (JR/invoke (JR/fget this :weblisketSession) :jm_getStoreName_0))
        (JR/fset this :modifyingStoreFrontInterface (StoreFront/jnew_1 (JR/fget this :request)))))

    
(defn jm_update_0 [this]
  (let [ l_success (volatile! nil) l_hashMapData (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Updated Successfully")
            (vreset! l_hashMapData (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_toHashMap_0))
            (JR/invoke (JR/invoke (JR/scall 'StoreFrontsEntityFactory :jm_getInstance_0) :jm_getStoreFrontsEntityInstance_0) :jm_update_1 @l_hashMapData)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "update()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to update storefronts table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_sendStoreCreatedEmails_0 [this]
  (let [ l_storeManagerEmailSubject (volatile! nil) l_adminEmailSubject (volatile! nil) l_stringBuffer (volatile! nil) l_adminEmailTextBody (volatile! nil) l_adminBasicEmailInfo (volatile! nil) l_storeAdminBasicEmailInfo (volatile! nil) l_storeAdminEmailInfo (volatile! nil) l_adminEmailInfo (volatile! nil) l_adminUserEmailEventHandler (volatile! nil) l_storeAdminUserEmailEventHandler (volatile! nil)]
        (vreset! l_storeManagerEmailSubject (str (JR/s "Store Manager Nofification For Store: ") (JR/s (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_getName_0))))
        (vreset! l_adminEmailSubject (str (JR/s "Admin Notification For Store: ") (JR/s (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_getName_0))))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "Store Created: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\n\n")
        (JR/invoke @l_stringBuffer :jm_append_1 "Click here for the Admin Interface:\n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_getCurrentHomeHostName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "/admin/login.jsp\n\n")
        (JR/invoke @l_stringBuffer :jm_append_1 "Goto Your Store:\n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_getCurrentHomeHostName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_getName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "/index.jsp")
        (JR/invoke @l_stringBuffer :jm_append_1 "\n\n")
        (JR/invoke @l_stringBuffer :jm_append_1 "UserName: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0))
        (vreset! l_adminEmailTextBody (JR/to-string-of @l_stringBuffer))
        (vreset! l_adminBasicEmailInfo (AdminEmailInfo/jnew_2 @l_adminEmailSubject @l_adminEmailTextBody))
        (vreset! l_storeAdminBasicEmailInfo (StoreEmailInfo/jnew_3 (JR/fget this :modifyingStoreFrontInterface) @l_storeManagerEmailSubject @l_adminEmailTextBody))
        (vreset! l_storeAdminEmailInfo (EmailInfo/jnew_1 @l_storeAdminBasicEmailInfo))
        (vreset! l_adminEmailInfo (EmailInfo/jnew_1 @l_adminBasicEmailInfo))
        (vreset! l_adminUserEmailEventHandler (JR/invoke (JR/scall 'AdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) (JR/sget 'UserEmailEventNameData "STORECREATED")))
        (vreset! l_storeAdminUserEmailEventHandler (JR/invoke (JR/scall 'StoreAdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_3 (JR/sget 'UserEmailEventNameData "STORECREATED") (JR/fget this :abeClientInformation) (JR/fget this :modifyingStoreFrontInterface)))
        (JR/invoke @l_storeAdminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "STORECREATED") @l_storeAdminEmailInfo)
        (JR/invoke @l_adminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "STORECREATED") @l_adminEmailInfo)))

    
(defn jm_install_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Intall StoreFront Successfully: ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke (JR/fget this :portion) :jm_getCurrent_0) :jm_intValue_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " of ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke (JR/invoke (JR/fget this :portion) :jm_getTotal_0) :jm_intValue_0))
                (vreset! l_success (JR/to-string-of @l_stringBuffer))
                (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_install_2 (JR/invoke (JR/invoke (JR/fget this :portion) :jm_getCurrent_0) :jm_intValue_0) (JR/invoke (JR/invoke (JR/fget this :portion) :jm_getTotal_0) :jm_intValue_0))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "install()")))
                (JR/jreturn @l_success))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_error "Failed to Install storefront")
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "install()" @l_e)))
                (JR/jreturn @l_error)) :else (throw jt)))))))))

    
(defn jm_insert_0 [this]
  (let [ l_success (volatile! nil) l_values (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (vreset! l_success "Added Successfully")
                (vreset! l_values (JR/invoke (JR/fget this :modifyingStoreFrontInterface) :jm_toVector_0))
                (JR/invoke (JR/invoke (JR/scall 'StoreFrontsEntityFactory :jm_getInstance_0) :jm_getStoreFrontsEntityInstance_0) :jm_insert_1 @l_values)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "insert()")))
                (JR/jreturn @l_success))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (vreset! l_error "Failed to add storefront")
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "insert()" @l_e)))
                (JR/jreturn @l_error)) :else (throw jt)))))))))

    
(defn jm_delete_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Delete Successfully")
            (JR/invoke (JR/invoke (JR/scall 'StoreFrontsEntityFactory :jm_getInstance_0) :jm_getStoreFrontsEntityInstance_0) :jm_delete_1 (JR/fget this :storeName))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "delete()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to delete storefronts table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "delete()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



