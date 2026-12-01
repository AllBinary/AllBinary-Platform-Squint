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

(ns UserHelper (:require-macros [JR]))

(JR/register 'UserHelper 'Table '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :hashMap nil)
  (JR/fdefault this :pageContext nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :path nil)
  (JR/fdefault this :portion nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (Table/jinit_0 this) (jinitfields this)
        (JR/fset this :hashMap @l_hashMap)
        (JR/fset this :pageContext @l_pageContext)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/fset this :path (str (JR/s (JR/scall 'URLGLOBALS :jm_getMainPath_0)) (JR/s (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))))
        (JR/fset this :portion (Portion/jnew_1 @l_hashMap)))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'UserHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_delete_0 [this]
  (let [ l_requestHashMap (volatile! nil) l_userName (volatile! nil) l_stringBuffer (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_requestHashMap (JR/invoke (RequestParams/jnew_1 (JR/fget this :request)) :jm_toHashMap_0))
            (vreset! l_userName (UserName/jnew_1 @l_requestHashMap))
            (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_deleteWhere_2 (JR/sget 'UserData "USERNAME") (JR/invoke @l_userName :jm_get_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Successfully Removed the user with ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/sget 'UserData "USERNAME"))
            (JR/invoke @l_stringBuffer :jm_append_1 "=")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_userName :jm_get_0))
            (JR/invoke @l_stringBuffer :jm_append_1 " from to the user table")
            (vreset! l_success (JR/to-string-of @l_stringBuffer))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "delete()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error (str (JR/s (str (JR/s "Failed to remove user with ") (JR/s (JR/sget 'UserData "USERNAME")))) (JR/s " from User table")))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "delete()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_insert_0 [this]
  (let [ l_userInterface (volatile! nil) l_enable (volatile! nil) l_values (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_userInterface (JR/scall 'NewUserFactory :jm_getInstance_2 (JR/fget this :request) (JR/fget this :hashMap)))
            (vreset! l_enable (JR/invoke (JR/fget this :hashMap) :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE)))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_enable))
                (do
                (JR/invoke @l_userInterface :jm_setEnable_1 @l_enable)))
            (vreset! l_values (JR/invoke @l_userInterface :jm_toVector_0))
            (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_insert_1 @l_values)
            (vreset! l_success "New User Successfully added to the Users Table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "add()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add User")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "add()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let [ l_user (volatile! nil) l_values (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_user (JR/scall 'NewUserFactory :jm_getInstance_2 (JR/fget this :request) (JR/fget this :hashMap)))
            (vreset! l_values (JR/invoke @l_user :jm_toHashMap_0))
            (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_update_2 (JR/invoke @l_user :jm_getUserName_0) @l_values)
            (vreset! l_success "New User Successfully added to the Users Table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "update()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add User")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_drop_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_dropTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this (JR/fget (JR/fget this :commonStrings) :DROP))))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to drop user table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :DROP) @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_create_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_createTable_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "create()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to create user table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "create()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_restore_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Restore Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_restoreTable_2 (JR/scall 'UserEntityFactory :jm_getInstance_0) (JR/fget this :portion)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "restore()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to restore backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "restore()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_backup_0 [this]
  (let [ l_success (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Restore Successful")
            (vreset! l_result (JR/invoke (JR/scall 'AbSqlTableUtil :jm_getInstance_0) :jm_backupTable_1 (JR/scall 'UserEntityFactory :jm_getInstance_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "backup()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to make backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backup()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



