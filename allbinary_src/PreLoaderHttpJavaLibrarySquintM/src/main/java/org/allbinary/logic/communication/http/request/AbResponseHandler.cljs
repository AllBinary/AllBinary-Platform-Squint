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
;; package org.allbinary.logic.communication.http.request

(ns AbResponseHandler (:require-macros [JR]))

(JR/register 'AbResponseHandler nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbResponseHandler)] (jinit_0 o) o))

    
(defn jm_sendJspTagRedirect_2 [p_pageContext p_e]
  (let [this nil l_pageContext (volatile! p_pageContext) l_e (volatile! p_e) l_logUtil (volatile! nil) l_e2 (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Jsp Tag Exception" "AbResponseHandler" "sendJspRedirect()" @l_e)))
            (AbResponseHandler/jm_sendRedirect_2 @l_pageContext (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :ERRORPAGE)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LICENSINGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Exception in Redirect Handling" "AbResponseHandler" "sendJspRedirect" @l_e)))
            (JR/jthrow (JR/jvm-new javax.servlet.jsp.JspTagException))) :else (throw jt)))))))

    
(defn jm_sendServletRedirect_2 [p_pageContext p_e]
  (let [this nil l_pageContext (volatile! p_pageContext) l_e (volatile! p_e) l_logUtil (volatile! nil) l_e2 (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Jsp Tag Exception" "AbResponseHandler" "sendJspRedirect()" @l_e)))
            (AbResponseHandler/jm_sendRedirect_2 @l_pageContext (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :ERRORPAGE)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LICENSINGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Exception in Redirect Handling" "AbResponseHandler" "sendJspRedirect" @l_e)))
            (JR/jthrow (JR/jvm-new javax.servlet.ServletException))) :else (throw jt)))))))

    
(defn jm_sendJspTagLicensingRedirect_2 [p_pageContext p_e]
  (let [this nil l_pageContext (volatile! p_pageContext) l_e (volatile! p_e) l_logUtil (volatile! nil) l_e2 (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Licensing Exception" "AbResponseHandler" "sendJspTagLicensingRedirect()" @l_e)))
            (AbResponseHandler/jm_sendRedirect_2 @l_pageContext (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :LICENSEERRORPAGE)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LICENSINGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Exception in Redirect Handling" "AbResponseHandler" "sendJspTagLicensingRedirect" @l_e)))
            (JR/jthrow (JR/jvm-new javax.servlet.jsp.JspTagException))) :else (throw jt)))))))

    
(defn jm_sendServletLicensingRedirect_2 [p_pageContext p_e]
  (let [this nil l_pageContext (volatile! p_pageContext) l_e (volatile! p_e) l_logUtil (volatile! nil) l_e2 (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (try (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :JSPTAGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Licensing Exception" "AbResponseHandler" "sendServletLicensingRedirect()" @l_e)))
            (AbResponseHandler/jm_sendRedirect_2 @l_pageContext (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :LICENSEERRORPAGE)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :LICENSINGERROR))
                (do
                (JR/invoke @l_logUtil :jm_put_4 "Exception in Redirect Handling" "AbResponseHandler" "sendServletLicensingRedirect" @l_e)))
            (JR/jthrow (JR/jvm-new javax.servlet.ServletException))) :else (throw jt)))))))

    
(defn jm_sendRedirect_2 [p_pageContext p_page]
  (let [this nil l_pageContext (volatile! p_pageContext) l_page (volatile! p_page) l_request (volatile! nil) l_response (volatile! nil) l_requestDispatcher (volatile! nil) l_e (volatile! nil)]
        (vreset! l_request (JR/invoke @l_pageContext :jm_getRequest_0))
        (vreset! l_response (JR/invoke @l_pageContext :jm_getResponse_0))
        (vreset! l_requestDispatcher (JR/invoke @l_request :jm_getRequestDispatcher_1 @l_page))
        (if (JR/invoke @l_response :jm_isCommitted_0)
            (do
            (JR/invoke @l_response :jm_sendRedirect_1 @l_page))
            (do
            (try (do
                (JR/invoke @l_requestDispatcher :jm_forward_2 @l_request @l_response))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/invoke @l_pageContext :jm_getOut_0) :jm_print_1 (str (JR/s "Error: ") (JR/s @l_page)))) :else (throw jt)))))))))



