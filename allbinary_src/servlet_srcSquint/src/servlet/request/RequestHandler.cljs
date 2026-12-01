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
;; package servlet.request

(ns RequestHandler (:require-macros [JR]))

(JR/register 'RequestHandler 'HttpServlet '[])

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
  (HttpServlet/jinit_0 this)
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'RequestHandler)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_config]
  (let [ l_config (volatile! p_config)]
        (JR/invoke-super 'HttpServlet this :jm_init_1 @l_config)))
(JR/signature 'RequestHandler :jm_init_1 "Lservlet/request/ServletConfig;" 'jm_init_1)

    
(defn jm_destroy_0 [this]
  (let []
        nil))

    
(defn jm_processRequest_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response) l_out (volatile! nil) l_workflowInterface (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke @l_response :jm_setContentType_1 "text/html")
            (vreset! l_out (JR/invoke @l_response :jm_getWriter_0))
            (vreset! l_workflowInterface (JR/scall 'RequestWorkFlowFactory :jm_getInstance_4 @l_request @l_response (JR/invoke this :jm_getServletConfig_0) (JR/invoke this :jm_getServletContext_0)))
            (if (some? @l_workflowInterface)
                (do
                (JR/invoke @l_out :jm_print_1 (JR/invoke @l_workflowInterface :jm_process_0))))
            (JR/invoke @l_out :jm_flush_0)
            (JR/invoke @l_out :jm_close_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SERVLETERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Servlet LicensingException" this "processRequest()" @l_e)))
            (JR/invoke @l_response :jm_sendRedirect_1 (JR/fget (JR/fget (JR/fget (JR/fget this :abcs) :globals) :URLGLOBALS) :LICENSEERRORPAGE)))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SERVLETERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Servlet Exception" this "processRequest()" @l_e)))
            (JR/invoke @l_response :jm_sendRedirect_1 (JR/fget (JR/fget (JR/fget (JR/fget this :abcs) :globals) :URLGLOBALS) :ERRORPAGE))) :else (throw jt)))))))
(JR/signature 'RequestHandler :jm_processRequest_2 "Lservlet/request/HttpServletRequest;Lservlet/request/HttpServletResponse;" 'jm_processRequest_2)

    
(defn jm_doGet_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'RequestHandler :jm_doGet_2 "Lservlet/request/HttpServletRequest;Lservlet/request/HttpServletResponse;" 'jm_doGet_2)

    
(defn jm_doPost_2 [this p_request p_response]
  (let [ l_request (volatile! p_request) l_response (volatile! p_response)]
        (JR/invoke this :jm_processRequest_2 @l_request @l_response)))
(JR/signature 'RequestHandler :jm_doPost_2 "Lservlet/request/HttpServletRequest;Lservlet/request/HttpServletResponse;" 'jm_doPost_2)

    
(defn jm_getServletInfo_0 [this]
  (let []
        "WorkFlow Request Handler"))



