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

;;TWB - Am I missing the correct Quote Request? Probably not
(ns QuoteRequestHelper (:require-macros [JR]))

(JR/register 'QuoteRequestHelper 'ModifyTable '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :storeFrontInterface nil)
  (JR/fdefault this :quoteRequest nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_request (volatile! nil) l_storeName (volatile! nil)]
    (ModifyTable/jinit_0 this) (jinitfields this)
        (vreset! l_request (JR/invoke @l_pageContext :jm_getRequest_0))
        (JR/fset this :weblisketSession (WeblisketSession/jnew_2 @l_hashMap @l_pageContext))
        (JR/fset this :quoteRequest (QuoteRequest/jnew_2 (JR/invoke (JR/fget this :weblisketSession) :jm_getUserName_0) @l_request))
        (vreset! l_storeName (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (if (some? @l_storeName)
            (do
            (JR/fset this :storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName)))))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'QuoteRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_isValid_0 [this]
  (let []
        (JR/invoke (JR/fget this :quoteRequest) :jm_isValid_0)))

    
(defn jm_validationInfo_0 [this]
  (let []
        (JR/invoke (JR/fget this :quoteRequest) :jm_validationInfo_0)))

    
(defn jm_insert_0 [this]
  (let [ l_values (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_values (JR/invoke (JR/fget this :quoteRequest) :jm_toVector_0))
            (JR/invoke (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0) :jm_insert_1 @l_values)
            (vreset! l_success "New QuoteRequest Successfully added to the QuoteRequest Table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "add()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add QuoteRequest")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "add()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let [ l_values (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_values (JR/invoke (JR/fget this :quoteRequest) :jm_toHashMap_0))
            (JR/invoke (JR/invoke (JR/scall 'QuoteRequestEntityFactory :jm_getInstance_0) :jm_getQuoteRequestEntityInstance_0) :jm_update_2 (JR/invoke (JR/fget this :quoteRequest) :jm_getUserName_0) @l_values)
            (vreset! l_success "New QuoteRequest Successfully updated")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "update()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to update QuoteRequest")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_delete_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED)))



