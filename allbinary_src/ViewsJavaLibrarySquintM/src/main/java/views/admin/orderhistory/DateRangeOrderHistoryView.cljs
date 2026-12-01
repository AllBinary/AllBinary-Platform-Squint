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
;; package views.admin.orderhistory

(ns DateRangeOrderHistoryView (:require-macros [JR]))

(JR/register 'DateRangeOrderHistoryView 'HttpStoreComponentView '[ValidationComponentInterface DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :VIEWALLORDERS nil)
  (JR/fdefault this :VIEWORDERSINLASTHOUR nil)
  (JR/fdefault this :VIEWORDERSINLASTDAY nil)
  (JR/fdefault this :VIEWORDERSINLASTWEEK nil)
  (JR/fdefault this :VIEWORDERSINLAST30DAYS nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :shipped nil)
  (JR/fdefault this :partiallyShipped nil)
  (JR/fdefault this :processing nil)
  (JR/fdefault this :preprocessing nil)
  (JR/fdefault this :cancelled nil)
  (JR/fdefault this :dateType nil)
  (JR/fdefault this :toDate nil)
  (JR/fdefault this :fromDate nil)
  (JR/fdefault this :fromYear nil)
  (JR/fdefault this :fromMonth nil)
  (JR/fdefault this :fromDay nil)
  (JR/fdefault this :fromHour nil)
  (JR/fdefault this :toYear nil)
  (JR/fdefault this :toMonth nil)
  (JR/fdefault this :toDay nil)
  (JR/fdefault this :toHour nil)
  (JR/fdefault this :command nil)
  (JR/fdefault this :ON nil)
  (JR/fdefault this :MAXLEN 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :VIEWALLORDERS "View All")
    (JR/fset this :VIEWORDERSINLASTHOUR "Last Hour")
    (JR/fset this :VIEWORDERSINLASTDAY "Last Day")
    (JR/fset this :VIEWORDERSINLASTWEEK "Last Week")
    (JR/fset this :VIEWORDERSINLAST30DAYS "30 Days")
    (JR/fset this :ON "on")
    (JR/fset this :MAXLEN 15)
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :request (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'DateRangeOrderHistoryView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :dateType (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "DATETYPE")))
        (JR/fset this :preprocessing (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "PREPROCESSINGNAME")))
        (JR/fset this :shipped (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "SHIPPEDNAME")))
        (JR/fset this :partiallyShipped (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "PARTIALLYSHIPPEDNAME")))
        (JR/fset this :processing (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "PROCESSINGNAME")))
        (JR/fset this :cancelled (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "CANCELLEDNAME")))
        (JR/fset this :fromYear (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "FROMYEAR")))
        (JR/fset this :fromMonth (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "FROMMONTH")))
        (JR/fset this :fromDay (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "FROMDAY")))
        (JR/fset this :fromHour (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "FROMHOUR")))
        (JR/fset this :toYear (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "TOYEAR")))
        (JR/fset this :toMonth (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "TOMONTH")))
        (JR/fset this :toDay (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "TODAY")))
        (JR/fset this :toHour (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'OrderHistoryData "TOHOUR")))
        (JR/fset this :command (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/sget 'GLOBALS2 "ADMINCOMMAND")))))

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let []
        (JR/invoke this :jm_addDomNodeInterface_1 this)))

    
(defn jm_view_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_stringBuffer (volatile! nil) l_node (volatile! nil) l_orderHistoryVector (volatile! nil) l_size (volatile! nil) l_orderHistory (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Attempt to View orders in (fromDate=")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :fromDate))
                (JR/invoke @l_stringBuffer :jm_append_1 ",toDate=")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :toDate))
                (JR/invoke @l_stringBuffer :jm_append_1 ") and status")
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "view")))
            (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'OrderData "ORDERS")))
            (if (and (some? (JR/fget this :preprocessing)) (== (JR/invoke (JR/fget this :preprocessing) :jm_compareTo_1 (JR/fget this :ON)) 0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Adding Preprocessing Orders" this "toXmlNode")))
                (vreset! l_orderHistoryVector (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_getOrders_3 (JR/sget 'OrderHistoryData "PREPROCESSING") (JR/fget this :fromDate) (JR/fget this :toDate)))
                (vreset! l_size (JR/invoke @l_orderHistoryVector :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_orderHistory (JR/invoke @l_orderHistoryVector :jm_get_1 @l_index))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_orderHistory :jm_toXmlNode_1 @l_document))))))
            (if (and (some? (JR/fget this :shipped)) (== (JR/invoke (JR/fget this :shipped) :jm_compareTo_1 (JR/fget this :ON)) 0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Adding Shipped Orders" this "toXmlNode")))
                (vreset! l_orderHistoryVector (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_getOrders_3 (JR/sget 'OrderHistoryData "SHIPPED") (JR/fget this :fromDate) (JR/fget this :toDate)))
                (vreset! l_size (JR/invoke @l_orderHistoryVector :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_orderHistory (JR/invoke @l_orderHistoryVector :jm_get_1 @l_index))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_orderHistory :jm_toXmlNode_1 @l_document))))))
            (if (and (some? (JR/fget this :partiallyShipped)) (== (JR/invoke (JR/fget this :partiallyShipped) :jm_compareTo_1 (JR/fget this :ON)) 0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Adding Partially Shipped Orders" this "toDomNode")))
                (vreset! l_orderHistoryVector (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_getOrders_3 (JR/sget 'OrderHistoryData "PARTIALLYSHIPPED") (JR/fget this :fromDate) (JR/fget this :toDate)))
                (vreset! l_size (JR/invoke @l_orderHistoryVector :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_orderHistory (JR/invoke @l_orderHistoryVector :jm_get_1 @l_index))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_orderHistory :jm_toXmlNode_1 @l_document))))))
            (if (and (some? (JR/fget this :processing)) (== (JR/invoke (JR/fget this :processing) :jm_compareTo_1 (JR/fget this :ON)) 0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Adding Processing Orders" this "toXmlNode")))
                (vreset! l_orderHistoryVector (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_getOrders_3 (JR/sget 'OrderHistoryData "PROCESSING") (JR/fget this :fromDate) (JR/fget this :toDate)))
                (vreset! l_size (JR/invoke @l_orderHistoryVector :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_orderHistory (JR/invoke @l_orderHistoryVector :jm_get_1 @l_index))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_orderHistory :jm_toXmlNode_1 @l_document))))))
            (if (and (some? (JR/fget this :cancelled)) (== (JR/invoke (JR/fget this :cancelled) :jm_compareTo_1 (JR/fget this :ON)) 0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Adding Cancelled Orders" this "view")))
                (vreset! l_orderHistoryVector (JR/invoke (JR/scall 'OrderHistoryEntityFactory :jm_getInstance_0) :jm_getOrders_3 (JR/sget 'OrderHistoryData "CANCELLED") (JR/fget this :fromDate) (JR/fget this :toDate)))
                (vreset! l_size (JR/invoke @l_orderHistoryVector :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_orderHistory (JR/invoke @l_orderHistoryVector :jm_get_1 @l_index))
                    (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_orderHistory :jm_toXmlNode_1 @l_document))))))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "PREPROCESSINGNAME") (JR/sget 'OrderHistoryData "PREPROCESSING")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "PROCESSINGNAME") (JR/sget 'OrderHistoryData "PROCESSING")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "CANCELLEDNAME") (JR/sget 'OrderHistoryData "CANCELLED")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "PARTIALLYSHIPPEDNAME") (JR/sget 'OrderHistoryData "PARTIALLYSHIPPED")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'OrderHistoryData "SHIPPEDNAME") (JR/sget 'OrderHistoryData "SHIPPED")))
            (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/sget 'GLOBALS2 "VIEWNAME") (JR/sget 'GLOBALS2 "VIEW")))
            (JR/jreturn @l_node))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :XSLLOGGINGERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :FAILURE) this "toXmlNode" @l_e)))
            (JR/jreturn nil)) :else (throw jt))))))))
(JR/signature 'DateRangeOrderHistoryView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_isValid_0 [this]
  (let [ l_isValid (volatile! nil) l_calendar (volatile! nil) l_currentTime (volatile! nil) l_rangeDate (volatile! nil) l_thirtyDays (volatile! nil) l_oneWeek (volatile! nil) l_oneDay (volatile! nil) l_oneHour (volatile! nil) l_rangeDateLong (volatile! nil) l_time (volatile! nil) l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_isValid true)
            (if (or (nil? (JR/fget this :dateType)) (and (not (== (JR/invoke (JR/fget this :dateType) :jm_compareTo_1 (JR/sget 'OrderHistoryData "TYPELONG")) 0)) (not (== (JR/invoke (JR/fget this :dateType) :jm_compareTo_1 (JR/sget 'OrderHistoryData "TYPECAESAR")) 0))))
                (do
                (vreset! l_isValid false)))
            (if (some? (JR/fget this :dateType))
                (do
                (if (== (JR/invoke (JR/fget this :dateType) :jm_compareTo_1 (JR/sget 'OrderHistoryData "TYPELONG")) 0)
                    (do
                    (vreset! l_calendar (java.util.Calendar/getInstance))
                    (vreset! l_currentTime (JR/invoke @l_calendar :jm_getTimeInMillis_0))
                    (vreset! l_rangeDate (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
                    (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/fget this :VIEWORDERSINLASTHOUR)) 0)
                        (do
                        (vreset! l_oneHour (JR/unchecked-multiply (JR/unchecked-multiply 60 60) 1000))
                        (vreset! l_rangeDate (JR/to-string-of (long @l_oneHour))))
                        (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/fget this :VIEWORDERSINLASTDAY)) 0)
                        (do
                        (vreset! l_oneDay (JR/unchecked-multiply (JR/unchecked-multiply (JR/unchecked-multiply 24 60) 60) 1000))
                        (vreset! l_rangeDate (JR/to-string-of (long @l_oneDay))))
                        (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/fget this :VIEWORDERSINLASTWEEK)) 0)
                        (do
                        (vreset! l_oneWeek (JR/unchecked-multiply (JR/unchecked-multiply (JR/unchecked-multiply (JR/unchecked-multiply 7 24) 60) 60) 1000))
                        (vreset! l_rangeDate (JR/to-string-of (long @l_oneWeek))))
                        (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/fget this :VIEWORDERSINLAST30DAYS)) 0)
                        (do
                        (vreset! l_thirtyDays (JR/unchecked-multiply (JR/unchecked-multiply (JR/unchecked-multiply (JR/unchecked-multiply 30 24) 60) 60) 1000))
                        (vreset! l_rangeDate (JR/to-string-of (long @l_thirtyDays))))
                        (if (== (JR/invoke (JR/fget this :command) :jm_compareTo_1 (JR/fget this :VIEWALLORDERS)) 0)
                        (do
                        (vreset! l_rangeDate (JR/to-string-of (long @l_currentTime)))))))))
                    (vreset! l_rangeDateLong (JR/invoke (long @l_rangeDate) :jm_longValue_0))
                    (JR/fset this :fromDate (JR/to-string-of (long (JR/unchecked-subtract @l_currentTime @l_rangeDateLong))))
                    (vreset! l_time (JR/new-string (JR/to-string-of (long @l_currentTime))))
                    (JR/fset this :toDate @l_time))
                    (if (== (JR/invoke (JR/fget this :dateType) :jm_compareTo_1 (JR/sget 'OrderHistoryData "TYPECAESAR")) 0)
                    (do
                    (vreset! l_calendar (java.util.Calendar/getInstance))
                    (JR/invoke (JR/scall 'TimeUtil :jm_getInstance_0) :jm_setCalendar_5 @l_calendar (JR/fget this :fromYear) (JR/fget this :fromMonth) (JR/fget this :fromDay) (JR/fget this :fromHour))
                    (JR/fset this :fromDate (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0))))
                    (JR/invoke (JR/scall 'TimeUtil :jm_getInstance_0) :jm_setCalendar_5 @l_calendar (JR/fget this :toYear) (JR/fget this :toMonth) (JR/fget this :toDay) (JR/fget this :toHour))
                    (JR/fset this :toDate (JR/to-string-of (long (JR/invoke @l_calendar :jm_getTimeInMillis_0)))))))
                (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :toDate)) (> (JR/slength (JR/fget this :toDate)) (JR/fget this :MAXLEN)))
                    (do
                    (vreset! l_isValid false)))
                (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :fromDate)) (> (JR/slength (JR/fget this :fromDate)) (JR/fget this :MAXLEN)))
                    (do
                    (vreset! l_isValid false)))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Attempt to View orders in (fromDate=")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :fromDate))
                (JR/invoke @l_stringBuffer :jm_append_1 ",toDate=")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :toDate))
                (JR/invoke @l_stringBuffer :jm_append_1 ")")
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (JR/jreturn @l_isValid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception in validation" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'DateRangeOrderHistoryView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let [ l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_result (StringMaker/jnew_0))
            (if (or (nil? (JR/fget this :dateType)) (and (not (== (JR/invoke (JR/fget this :dateType) :jm_compareTo_1 (JR/sget 'OrderHistoryData "TYPELONG")) 0)) (not (== (JR/invoke (JR/fget this :dateType) :jm_compareTo_1 (JR/sget 'OrderHistoryData "TYPECAESAR")) 0))))
                (do
                (JR/invoke @l_result :jm_append_1 "DATETYPE not recognized")))
            (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :toDate)) (> (JR/slength (JR/fget this :toDate)) (JR/fget this :MAXLEN)))
                (do
                (JR/invoke @l_result :jm_append_1 "Invalid To Date")))
            (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :fromDate)) (> (JR/slength (JR/fget this :fromDate)) (JR/fget this :MAXLEN)))
                (do
                (JR/invoke @l_result :jm_append_1 "Invalid From Date")))
            (JR/jreturn (JR/to-string-of @l_result)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Getting Validation Info")) :else (throw jt))))))))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'HttpStoreComponentView this :jm_getTransformInfoInterface_0)))



