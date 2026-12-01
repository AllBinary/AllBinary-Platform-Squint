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

(ns QuoteHelper (:require-macros [JR]))

(JR/register 'QuoteHelper 'BasicTable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :abeClientInformation nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :portion nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :abeClientInformation (JR/scall 'ServiceClientInformationInterfaceFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil)]
    (BasicTable/jinit_0 this) (jinitfields this)
        (vreset! l_storeName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (some? @l_storeName)
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName)))
            (do
            (JR/fset this :storeFrontInterface (StoreFront/jnew_0))))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
        (JR/fset this :portion (Portion/jnew_1 @l_hashMap)))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'QuoteHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_emailUser_1 [this p_quoteRequest]
  (let [ l_quoteRequest (volatile! p_quoteRequest) l_user (volatile! nil) l_userEmailSubject (volatile! nil) l_stringBuffer (volatile! nil) l_userEmailTextBody (volatile! nil) l_basicEmailInfo (volatile! nil) l_emailInfo (volatile! nil) l_userEmailEventHandler (volatile! nil)]
        (vreset! l_user (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_getUser_1 (JR/invoke @l_quoteRequest :jm_getUserName_0)))
        (vreset! l_userEmailSubject "Quote Request Receipt")
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "This is just a verification email. ")
        (JR/invoke @l_stringBuffer :jm_append_1 "We usually respond to quote request within 24 hours.")
        (JR/invoke @l_stringBuffer :jm_append_1 "\n\nThank You For Your Business.")
        (vreset! l_userEmailTextBody (JR/to-string-of @l_stringBuffer))
        (vreset! l_basicEmailInfo (StoreEmailInfo/jnew_3 (JR/fget this :storeFrontInterface) @l_userEmailSubject @l_userEmailTextBody))
        (vreset! l_emailInfo (EmailInfo/jnew_1 @l_basicEmailInfo))
        (vreset! l_userEmailEventHandler (JR/invoke (JR/scall 'UserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_3 (JR/fget this :abeClientInformation) (JR/sget 'UserEmailEventNameData "QUOTEREQUEST") @l_user))
        (JR/invoke @l_userEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "QUOTEREQUEST") @l_emailInfo)))
(JR/signature 'QuoteHelper :jm_emailUser_1 "Lorg/allbinary/business/user/quoterequest/QuoteRequest;" 'jm_emailUser_1)

    
(defn jm_emailAdmins_1 [this p_quoteRequest]
  (let [ l_quoteRequest (volatile! p_quoteRequest) l_adminEmailSubject (volatile! nil) l_stringBuffer (volatile! nil) l_adminEmailTextBody (volatile! nil) l_basicEmailInfo (volatile! nil) l_emailInfo (volatile! nil) l_storeAdminUserEmailEventHandler (volatile! nil) l_adminUserEmailEventHandler (volatile! nil)]
        (vreset! l_adminEmailSubject "Quote Request")
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nUserName: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_quoteRequest :jm_getUserName_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nProject Info: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_quoteRequest :jm_getProjectInfo_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nUser Comments: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_quoteRequest :jm_getUserComments_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nBudget: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_quoteRequest :jm_getBudget_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nTime Frame: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_quoteRequest :jm_getTimeFrame_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "\nComments: \n")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_quoteRequest :jm_getComments_0))
        (vreset! l_adminEmailTextBody (JR/to-string-of @l_stringBuffer))
        (vreset! l_basicEmailInfo (StoreEmailInfo/jnew_3 (JR/fget this :storeFrontInterface) @l_adminEmailSubject @l_adminEmailTextBody))
        (vreset! l_emailInfo (EmailInfo/jnew_1 @l_basicEmailInfo))
        (vreset! l_storeAdminUserEmailEventHandler (JR/invoke (JR/scall 'AdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_2 (JR/fget this :abeClientInformation) (JR/sget 'UserEmailEventNameData "QUOTEREQUEST")))
        (vreset! l_adminUserEmailEventHandler (JR/invoke (JR/scall 'StoreAdminUserEmailEventHandlerSingletons :jm_getInstance_0) :jm_getInstance_3 (JR/sget 'UserEmailEventNameData "QUOTEREQUEST") (JR/fget this :abeClientInformation) (JR/fget this :storeFrontInterface)))
        (JR/invoke @l_storeAdminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "QUOTEREQUEST") @l_emailInfo)
        (JR/invoke @l_adminUserEmailEventHandler :jm_receiveEmailInfo_2 (JR/sget 'UserEmailEventNameData "QUOTEREQUEST") @l_emailInfo)))
(JR/signature 'QuoteHelper :jm_emailAdmins_1 "Lorg/allbinary/business/user/quoterequest/QuoteRequest;" 'jm_emailAdmins_1)

    
(defn jm_email_0 [this]
  (let [ l_quoteRequestEntity (volatile! nil) l_userName (volatile! nil) l_vector (volatile! nil) l_id (volatile! nil) l_size (volatile! nil) l_nextId (volatile! nil) l_index (volatile! nil) l_quoteRequest (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_quoteRequestEntity (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0))
            (vreset! l_userName (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0))
            (vreset! l_vector (JR/invoke @l_quoteRequestEntity :jm_getIds_1 @l_userName))
            (vreset! l_id 0)
            (vreset! l_size (JR/invoke @l_vector :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_nextId (JR/invoke (JR/invoke @l_vector :jm_get_1 @l_index) :jm_intValue_0))
                (if (< @l_id @l_nextId)
                    (do
                    (vreset! l_id @l_nextId)))))
            (vreset! l_quoteRequest (JR/invoke @l_quoteRequestEntity :jm_get_2 @l_userName @l_id))
            (if (some? @l_quoteRequest)
                (do
                (JR/invoke this :jm_emailUser_1 @l_quoteRequest)
                (JR/invoke this :jm_emailAdmins_1 @l_quoteRequest)
                (JR/jreturn "Thank You For Your Business.<p/>"))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "No Quote Request")))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :EMAILLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "email" @l_e)))
            (JR/jreturn "Thank You For Your Business.<p>")) :else (throw jt))))))))

    
(defn jm_drop_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (JR/invoke (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0) :jm_dropTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this (JR/fget (JR/fget this :commonStrings) :DROP))))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to drop QuoteRequest table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :DROP) @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_create_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (JR/invoke (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0) :jm_createTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "create()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to create new QuoteRequest table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "create()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_restore_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Restore Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_restoreTable_2 (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0) (JR/fget this :portion)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "restore()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to restore backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "restore()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_backup_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Restore Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_backupTable_1 (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "backup()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to make backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backup()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



