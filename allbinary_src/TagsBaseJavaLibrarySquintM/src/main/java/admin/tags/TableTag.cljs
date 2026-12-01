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
;; package admin.tags

(ns TableTag (:require-macros [JR]))

(JR/register 'TableTag 'PropertiesTag '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :enabled nil)
  (JR/fdefault this :tagHelperFactoryInterface nil)
  (JR/fdefault this :tagRequestHelperFactoryInterface nil)
  (JR/fdefault this :requestObject nil)
  (JR/fdefault this :current nil)
  (JR/fdefault this :total nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    (PropertiesTag/jinit_0 this) (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TableTag)] (jinit_0 o) o))

    
(defn jm_setIsSelected_1 [this p_enabled]
  (let [ l_enabled (volatile! p_enabled)]
        (JR/fset this :enabled @l_enabled)))
(JR/signature 'TableTag :jm_setIsSelected_1 "Ljava/lang/String;" 'jm_setIsSelected_1)

    
(defn jm_isEnabled_0 [this]
  (let [](JR/method
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :enabled)))
            (do
            (if (or (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_getFromString_1 (JR/fget this :enabled)) (== (JR/invoke (JR/fget this :enabled) :jm_compareTo_1 "on") 0))
                (do
                (JR/jreturn true)))))
        false)))

    
(defn jm_setTagHelperFactory_1 [this p_tagHelperFactoryInterface]
  (let [ l_tagHelperFactoryInterface (volatile! p_tagHelperFactoryInterface)]
        (JR/fset this :tagHelperFactoryInterface @l_tagHelperFactoryInterface)))
(JR/signature 'TableTag :jm_setTagHelperFactory_1 "Ladmin/taghelpers/TagHelperFactoryInterface;" 'jm_setTagHelperFactory_1)

    
(defn jm_getTagHelperFactoryInterface_0 [this]
  (let []
        (JR/fget this :tagHelperFactoryInterface)))

    
(defn jm_setTagRequestHelperFactory_1 [this p_tagHelperFactoryInterface]
  (let [ l_tagHelperFactoryInterface (volatile! p_tagHelperFactoryInterface)]
        (JR/fset this :tagRequestHelperFactoryInterface @l_tagHelperFactoryInterface)))
(JR/signature 'TableTag :jm_setTagRequestHelperFactory_1 "Ladmin/taghelpers/TagHelperFactoryInterface;" 'jm_setTagRequestHelperFactory_1)

    
(defn jm_getTagRequestHelperFactoryInterface_0 [this]
  (let []
        (JR/fget this :tagRequestHelperFactoryInterface)))

    
(defn jm_setCurrent_1 [this p_current]
  (let [ l_current (volatile! p_current)]
        (JR/fset this :current @l_current)))
(JR/signature 'TableTag :jm_setCurrent_1 "Ljava/lang/Integer;" 'jm_setCurrent_1)

    
(defn jm_getCurrent_0 [this]
  (let []
        (JR/fget this :current)))

    
(defn jm_setTotal_1 [this p_total]
  (let [ l_total (volatile! p_total)]
        (JR/fset this :total @l_total)))
(JR/signature 'TableTag :jm_setTotal_1 "Ljava/lang/Integer;" 'jm_setTotal_1)

    
(defn jm_getTotal_0 [this]
  (let []
        (JR/fget this :total)))

    
(defn jm_drop_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getTagHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "drop" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to drop table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :DROP) @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_create_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getTagHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "create" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to create table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "create()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_restore_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getTagHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "restore" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to restore backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "restore()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_backup_0 [this]
  (let [ l_anyType (volatile! nil) l_addressHelperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getTagHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))
            (vreset! l_addressHelperClass (JR/class-name @l_anyType))
            (vreset! l_method (JR/invoke @l_addressHelperClass :jm_getMethod_2 "backup" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 @l_anyType nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to make backup")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "backup()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_insert_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/fget this :requestObject)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "insert" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :requestObject) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to insert")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "insert()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_delete_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/fget this :requestObject)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 (JR/fget (JR/fget this :commonStrings) :delete) nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :requestObject) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to delete")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "delete()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let [ l_helperClass (volatile! nil) l_method (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_helperClass (JR/class-name (JR/fget this :requestObject)))
            (vreset! l_method (JR/invoke @l_helperClass :jm_getMethod_2 "update" nil))
            (vreset! l_result (JR/invoke @l_method :jm_invoke_2 (JR/fget this :requestObject) nil))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to update")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_doStartTag_0 [this]
  (let [ l_request (volatile! nil) l_stringBuffer (volatile! nil) l_output (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (vreset! l_request (JR/invoke (JR/fget this :pageContext) :jm_getRequest_0))
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "TableTag Helper: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name (JR/invoke this :jm_getTagHelperFactoryInterface_0)))
                (JR/invoke @l_stringBuffer :jm_append_1 " Request URI: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_request :jm_getRequestURI_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
            (if (some? (JR/invoke this :jm_getTagRequestHelperFactoryInterface_0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TableTag RequestHelper: ") (JR/s (JR/class-name (JR/invoke this :jm_getTagRequestHelperFactoryInterface_0)))) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG)))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "TableTag RequestHelper: null" this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAG))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TableTag this.getCommand(): ") (JR/s (JR/invoke this :jm_getCommand_0))) this (JR/fget (JR/fget this :tagStrings) :DO_START_TAG))))
            (if (JR/invoke this :jm_isEnabled_0)
                (do
                (if (some? (JR/invoke this :jm_getCommand_0))
                    (do
                    (if (or (or (or (or (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :INSERT)) 0) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/scall 'SqlStrings :jm_getInstance_0) :INSERT_INTO)) 0)) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :DELETE)) 0)) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :UPDATE)) 0)) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/scall 'SqlStrings :jm_getInstance_0) :UPDATE)) 0))
                        (do
                        (JR/fset this :requestObject (JR/invoke (JR/invoke this :jm_getTagRequestHelperFactoryInterface_0) :jm_getInstance_2 (JR/invoke this :jm_getPropertiesHashMap_0) (JR/fget this :pageContext)))))
                    (if (or (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :INSERT)) 0) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/scall 'SqlStrings :jm_getInstance_0) :INSERT_INTO)) 0))
                        (do
                        (JR/invoke this :jm_insert_0))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :DELETE)) 0)
                        (do
                        (JR/invoke this :jm_delete_0))
                        (if (or (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :UPDATE)) 0) (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/scall 'SqlStrings :jm_getInstance_0) :UPDATE)) 0))
                        (do
                        (JR/invoke this :jm_update_0)))))
                    (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "BACKUP")) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_backup_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />")))))
                        (JR/jreturn (JR/sget 'TableTag "SKIP_BODY")))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/sget 'GLOBALS2 "RESTORE")) 0)
                        (do
                        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 "current" (JR/invoke this :jm_getCurrent_0))
                        (JR/invoke (JR/invoke this :jm_getPropertiesHashMap_0) :jm_put_2 "total" (JR/invoke this :jm_getTotal_0))
                        (vreset! l_output (JR/invoke this :jm_restore_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />")))))
                        (JR/jreturn (JR/sget 'TableTag "SKIP_BODY")))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :DROP)) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_drop_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />")))))
                        (JR/jreturn (JR/sget 'TableTag "SKIP_BODY")))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :CREATE)) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_create_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />")))))
                        (JR/jreturn (JR/sget 'TableTag "SKIP_BODY")))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :INSERT)) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_insert_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />"))))))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :DELETE)) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_delete_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />"))))))
                        (if (== (JR/invoke (JR/invoke this :jm_getCommand_0) :jm_compareTo_1 (JR/fget (JR/fget this :commonStrings) :UPDATE)) 0)
                        (do
                        (vreset! l_output (JR/invoke this :jm_update_0))
                        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGEXTRAOUTPUT))
                            (do
                            (JR/invoke (JR/invoke (JR/fget this :pageContext) :jm_getOut_0) :jm_print_1 (str (JR/s @l_output) (JR/s "<br />")))))))))))))))))
            (JR/jreturn (JR/sget 'TableTag "EVAL_BODY_INCLUDE")))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagLicensingRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'TableTag "SKIP_BODY")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'AbResponseHandler :jm_sendJspTagRedirect_2 (JR/fget this :pageContext) @l_e)
            (JR/jreturn (JR/sget 'TableTag "SKIP_BODY"))) :else (throw jt))))))))



