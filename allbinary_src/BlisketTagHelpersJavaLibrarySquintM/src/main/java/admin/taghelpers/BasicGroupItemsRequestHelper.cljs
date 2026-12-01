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

(ns BasicGroupItemsRequestHelper (:require-macros [JR]))

(JR/register 'BasicGroupItemsRequestHelper 'ModifyTable '[])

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
  (JR/fdefault this :itemOne nil)
  (JR/fdefault this :itemTwo nil)
  (JR/fdefault this :itemThree nil)
  (JR/fdefault this :itemFour nil)
  (JR/fdefault this :itemFive nil)
  (JR/fdefault this :itemSix nil)
  (JR/fdefault this :itemSeven nil)
  (JR/fdefault this :itemEight nil)
  (JR/fdefault this :itemNine nil)
  (JR/fdefault this :itemTen nil)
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
  (let [o (JR/alloc 'BasicGroupItemsRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :id (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/fget this :basicItemData) :ID)))
        (JR/fset this :itemOne (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_ONE")))
        (JR/fset this :itemTwo (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_TWO")))
        (JR/fset this :itemThree (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_THREE")))
        (JR/fset this :itemFour (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_FOUR")))
        (JR/fset this :itemFive (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_FIVE")))
        (JR/fset this :itemSix (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_SIX")))
        (JR/fset this :itemSeven (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_SEVEN")))
        (JR/fset this :itemEight (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_EIGHT")))
        (JR/fset this :itemNine (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_NINE")))
        (JR/fset this :itemTen (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'BasicGroupItemData "ITEM_TEN")))
        (JR/fset this :timeEntered (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED)))
        (JR/fset this :lastModified (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)))))

    
(defn jm_getHashMap_0 [this]
  (let [ l_values (volatile! nil) l_calendar (volatile! nil) l_time (volatile! nil)]
        (vreset! l_values (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/fget this :basicItemData) :ID) (JR/fget this :id))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_ONE") (JR/fget this :itemOne))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_TWO") (JR/fget this :itemTwo))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_THREE") (JR/fget this :itemThree))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_FOUR") (JR/fget this :itemFour))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_FIVE") (JR/fget this :itemFive))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_SIX") (JR/fget this :itemSix))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_SEVEN") (JR/fget this :itemSeven))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_EIGHT") (JR/fget this :itemEight))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_NINE") (JR/fget this :itemNine))
        (JR/invoke @l_values :jm_put_2 (JR/sget 'BasicGroupItemData "ITEM_TEN") (JR/fget this :itemTen))
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
        (JR/invoke @l_values :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED) @l_time)
        @l_values))

    
(defn jm_insert_0 [this]
  (let [ l_calendar (volatile! nil) l_time (volatile! nil) l_values (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_calendar (java.util.Calendar/getInstance))
            (vreset! l_time (JR/new-string (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))
            (vreset! l_values (BasicArrayListD/jnew_0))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :id))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemOne))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemTwo))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemThree))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemFour))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemFive))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemSix))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemSeven))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemEight))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemNine))
            (JR/invoke @l_values :jm_add_1 (JR/fget this :itemTen))
            (JR/invoke @l_values :jm_add_1 @l_time)
            (JR/invoke @l_values :jm_add_1 @l_time)
            (JR/invoke (JR/invoke (JR/scall 'BasicGroupItemsEntityFactory :jm_getInstance_0) :jm_getBasicGroupItemsEntityInstance_0) :jm_insert_1 @l_values)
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
            (JR/invoke (JR/invoke (JR/scall 'BasicGroupItemsEntityFactory :jm_getInstance_0) :jm_getBasicGroupItemsEntityInstance_0) :jm_delete_1 (JR/fget this :id))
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
            (JR/invoke (JR/invoke (JR/scall 'BasicGroupItemsEntityFactory :jm_getInstance_0) :jm_getBasicGroupItemsEntityInstance_0) :jm_update_1 @l_values)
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



