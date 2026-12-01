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

(ns BasicOptionItemsRequestHelper (:require-macros [JR]))

(JR/register 'BasicOptionItemsRequestHelper 'ModifyTable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :optionOneTitle nil)
  (JR/fdefault this :defaultOptionItem nil)
  (JR/fdefault this :defaultOptionValue nil)
  (JR/fdefault this :optionItem nil)
  (JR/fdefault this :optionValue nil)
  (JR/fdefault this :timeEntered nil)
  (JR/fdefault this :lastModified nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
    (ModifyTable/jinit_0 this) (jinitfields this)
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'BasicOptionItemsRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :optionItem (BasicArrayListD/jnew_0))
        (JR/fset this :optionValue (BasicArrayListD/jnew_0))
        (JR/fset this :id (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/fget this :basicItemData) :ID)))
        (JR/fset this :optionOneTitle (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_TITLE")))
        (JR/fset this :defaultOptionItem (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "DEFAULT_OPTION_ITEM")))
        (JR/fset this :defaultOptionValue (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "DEFAULT_OPTION_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_ONE_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_ONE_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_TWO_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_TWO_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_THREE_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_THREE_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_FOUR_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_FOUR_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_FIVE_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_FIVE_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_SIX_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_SIX_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_SEVEN_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_SEVEN_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_EIGHT_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_EIGHT_VALUE")))
        (JR/invoke (JR/fget this :optionItem) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_NINE_ITEM")))
        (JR/invoke (JR/fget this :optionValue) :jm_add_1 (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicOptionItemData "OPTION_ONE_NINE_VALUE")))
        (JR/fset this :timeEntered (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)))
        (JR/fset this :lastModified (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)))))

    
(defn jm_getHashMap_0 [this]
  (let [ l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_values (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/fget this :basicItemData) :ID) (JR/fget this :id))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_ONE_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_ONE_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 0))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_TWO_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 1))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_TWO_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 1))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_THREE_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 2))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_THREE_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 2))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_FOUR_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 3))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_FOUR_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 3))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_FIVE_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 4))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_FIVE_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 4))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_SIX_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 5))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_SIX_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 5))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_SEVEN_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 6))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_SEVEN_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 6))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_EIGHT_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 7))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_EIGHT_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 7))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_NINE_ITEM") (JR/invoke (JR/fget this :optionItem) :jm_get_1 8))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicOptionItemData "OPTION_ONE_NINE_VALUE") (JR/invoke (JR/fget this :optionValue) :jm_get_1 8))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_values))

    
(defn jm_insert_0 [this]
  (let [ l_calendar (volatile! nil) l_time (volatile! nil) l_values (volatile! nil) l_size (volatile! nil) l_index (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (vreset! l_values (BasicArrayListD/jnew_0))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :id))
            (vreset! l_size (JR/invoke (JR/fget this :optionValue) :jm_size_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_values :jm_add_1 (JR/invoke (JR/fget this :optionValue) :jm_get_1 @l_index))
                (JR/invoke @l_values :jm_add_1 (JR/invoke (JR/fget this :optionItem) :jm_get_1 @l_index))))
            (JR/invoke @l_values :jm_add_1 @l_time)
            (JR/invoke @l_values :jm_add_1 @l_time)
            (JR/invoke (JR/invoke (JR/scall 'BasicOptionItemsEntityFactory :jm_getInstance_0) :jm_getBasicOptionItemsEntityInstance_0) :jm_insert_1 @l_values)
            (vreset! l_success (str (JR/s (str (JR/s "Successfully inserted ") (JR/s (JR/fget this :id)))) (JR/s " into items table")))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "insert()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error (str (JR/s (str (JR/s "Failed to insert ") (JR/s (JR/fget this :id)))) (JR/s " into items table")))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "inserts()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_delete_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/invoke (JR/scall 'BasicOptionItemsEntityFactory :jm_getInstance_0) :jm_getBasicOptionItemsEntityInstance_0) :jm_delete_1 (JR/fget this :id))
            (vreset! l_success "Successfully deleted")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "delete()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to delete")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "delete()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let [ l_success (volatile! nil) l_values (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Update Pricing Successful")
            (vreset! l_values (JR/invoke this :jm_getHashMap_0))
            (JR/invoke (JR/invoke (JR/scall 'BasicOptionItemsEntityFactory :jm_getInstance_0) :jm_getBasicOptionItemsEntityInstance_0) :jm_update_1 @l_values)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/fget this :id)) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 @l_success)) this "update()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error (str (JR/s "Failed to update: ") (JR/s (JR/fget this :id))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



